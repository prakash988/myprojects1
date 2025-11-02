package com.bcpraha.prj.hdsm.bl.facade.anfrage;

import static com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils.createDummyResourceKey;
import static com.bcpraha.common.util.common.BCsExceptionFactory.illegalStateException;
import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;
import static com.bcpraha.prj.hdsm.bl.facade.anfrage.BCsAnfrageFacadeHelper.initializeKulanzStatusInfoOto;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;


import com.bcpraha.common.common.BCcgdDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.util.common.BCsDateUtils;
import com.bcpraha.common.util.common.BCsObjectUtils;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.anfrage.*;
import com.bcpraha.common.common.i18n.BCrBCBundle;
import com.bcpraha.common.util.grid.enums.BCnListItemState;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageTypProgramCode;
import com.bcpraha.prj.hdsm.bl.common.common.BCnCommentRecipientType;
import com.bcpraha.prj.hdsm.bl.common.common.BCnTrueFalseUndefined;
import com.bcpraha.prj.hdsm.bl.core.system.BCiDocumentCore;
import com.bcpraha.prj.hdsm.bl.facade.common.BCsTOFactoryUtils;
import com.bcpraha.prj.hdsm.common.to.anfrage.*;
import com.bcpraha.prj.hdsm.common.to.anfrage.email.BCiAnfrageEmailNotificationTO;
import com.bcpraha.prj.hdsm.common.to.common.*;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzBemerkungEO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzBemerkungFuerEO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzTypEO;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;
import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCcgdGridConfigFieldITO;
import com.bcpraha.common.common.grid.BCcgdGridConfigSortITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.common.BCsBeanUtils;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.export.BCiExportDataCommand;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.hdsm.bl.common.common.BCnAdminInternAllClassification;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnAnfrageGridViewType;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnGridLocation;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.util.BCsLocalizedEnumListComparator;
import com.bcpraha.prj.hdsm.bl.common.util.BCsLocalizedEnumUtils;
import com.bcpraha.prj.hdsm.bl.core.admin.BCiAdminTOHelper;
import com.bcpraha.prj.hdsm.bl.core.anfrage.BCiAnfrageAnlassCore;
import com.bcpraha.prj.hdsm.bl.core.anfrage.BCiAnfrageCore;
import com.bcpraha.prj.hdsm.bl.core.anfrage.BCiAnfrageSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.anfrage.BCiKulanzquoteSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.anfrage.BCiMeineAnfrageTOHelper;
import com.bcpraha.prj.hdsm.bl.core.benutzer.BCiRechtCore;
import com.bcpraha.prj.hdsm.bl.core.common.BCiRegionDistrictCore;
import com.bcpraha.prj.hdsm.bl.core.haendler.BCiHaendlerCore;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.hdsm.bl.facade.haendler.BCiHaendlerFacade;
import com.bcpraha.prj.hdsm.common.to.admin.BCcgdDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCcgdRegionOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiDistriktTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiRegionOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiRegionTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCcgdAnfrageBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCcgdAnfrageDefaultInfoOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCcgdHaendlerWithNameShortInfoOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCcgdKulanzquoteReportOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCcgdMeineAnfragePortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCcgdMeineAnfragePortletDataOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCcgdMeineAnfragePortletDataRowOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiAnfrageBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiAnfrageBasicInfoRequestITO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiAnfrageCommentItemOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiAnfrageDefaultInfoOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiAnfrageHistorieItemOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiKulanzquoteBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiMeineAnfragePortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiMeineAnfragePortletDataOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiMeineAnfragePortletDataRowOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCigdAnfrageBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCigdAnfrageBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCigdAnfrageDefaultInfoOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCigdKulanzquoteBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCcgdCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCcgdCommonString4ComboOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonString4ComboOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCigdCommonString4ComboOTO;
import com.bcpraha.prj.hdsm.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.hdsm.common.to.grid.BCcgdHdsmDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.grid.BCigdHdsmDataFilterITO;
import com.bcpraha.prj.hdsm.dal.dao.anfrage.BCiAnfrageDAO;
import com.bcpraha.prj.hdsm.dal.dao.benutzer.BCiBenutzerDAO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzAnlassEO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzAnlassLoesungEO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzEO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzEinzelfreigabeEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerVerantwortlichFuerDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerVerantwortlichFuerRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;

/**
 * <p>
 * Title: {@link BCcAnfrageFacade}
 * </p>
 * <p>
 * Description: AnfrageFacade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 17-05-2023 16:53
 */
@Transactional
@Service
@Validated
public class BCcAnfrageFacade extends BCcCommonFacade implements BCiAnfrageFacade {
	private static final long ID_BENUTZER_GRP_FUER_HDL__HDL = -1L;

	@Autowired BCiAnfrageSecurityResolver anfrageSecurityResolver;

	@Autowired BCiKulanzquoteSecurityResolver kulanzquoteSecurityResolver;

	@Autowired private BCiAnfrageCore anfrageCore;

	@Autowired private BCiRechtCore rechtCore;

	@Autowired private BCiRegionDistrictCore regionDistrictCore;

	@Autowired private BCiAdminTOHelper adminTOHelper;

	@Autowired private BCiBenutzerDAO benutzerDAO;

	@Autowired private BCiGridConfigurationManager configurationManager;

	@Autowired private BCiMeineAnfrageTOHelper anfrageTOHelper;

	@Autowired private BCiAnfrageAnlassCore anfrageAnlassCore;

	@Autowired private BCiHaendlerCore haendlerCore;

	@Autowired private BCiHaendlerFacade haendlerFacade;

	@Autowired private BCcKulanzquoteService kulanzquoteService;

	@Autowired	private BCiDocumentCore documentCore;

//	@Autowired private BCcAnfrageEmailService anfrageEmailService;

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.KULANZQUOTE_SECURITY_ACTION.VIEW_KULANZQUOTE_LIST)
	public BCigdKulanzquoteBrowseViewOTO getKulanzquoteBrowseData(BCiDataFilterITO<?> aDataFilter, Integer aJahr) {
		BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();
		BCnPermissionLevel browsePermissionLevel = kulanzquoteSecurityResolver.resolveKulanzquoteViewingPermissionLevel(sessionBenutzer);

		BCigdKulanzquoteBrowseViewOTO browseOto = anfrageCore.getKulanzquoteBrowseData(aDataFilter, sessionBenutzer, aJahr);
		browseOto.setKulanzquoteListExportPermissionLevel(browsePermissionLevel);
		return browseOto;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.VIEW_ANFRAGE_LIST)
	public BCigdAnfrageBrowseViewOTO getBrowseData(BCiDataFilterITO<?> aDataFilter) {
		BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();
		BCnPermissionLevel browsePermissionLevel = anfrageSecurityResolver.resolveAnfrageViewingPermissionLevel(sessionBenutzer);

		BCigdAnfrageBrowseViewOTO browseOto = anfrageCore.getBrowseData(aDataFilter, sessionBenutzer);
		browseOto.setAnfrageListExportPermissionLevel(browsePermissionLevel);
		return browseOto;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.VIEW_ANFRAGE_LIST)

	public BCiGridConfigurationOTO modifyAnfrageGridConfiguration(
			BCnAnfrageGridViewType aViewType,
			BCnMeineAnfragePortletFilteringEntity aFilteringEntity,
			String aFilterValue,
			BCiGridConfigurationOTO aGridConfiguration) {

		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridConfiguration.getSimpleCriteria();
		BCcFilterBinaryCondition<String> stringFilterCondition;

		stringFilterCondition = BCsFilterUtils.createCondition(
				BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ERSTELLT_ROLLE,
				BCnComparisonOperator.EQUALS,
				this.getSessionBenutzer().getCurrentBenutzerRole().getText());

		logicalNode.getChildList().add(stringFilterCondition);

		aGridConfiguration = this.modifyMeineAnfrageGridConfiguration(
				aViewType,
				aGridConfiguration,
				aFilteringEntity,
				aFilterValue);

		//modifyGridConfiguration(aGridConfiguration, null, null, null);

		return aGridConfiguration;
	}


	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.VIEW_ANFRAGE_LIST)
	public BCiMeineAnfragePortletDataOTO getPortletData(
			BCnMeineAnfragePortletFilteringEntity aFilteringEntity, String aSecondComponentValue) {

		BCcgdMeineAnfragePortletDataOTO portletDataOTO = new BCcgdMeineAnfragePortletDataOTO();

		portletDataOTO.setComboTitle(BCnMeineAnfragePortletFilteringEntity.DISTRICT_DIRECTOR.equals(aFilteringEntity)?"Distrikt":
				BCnMeineAnfragePortletFilteringEntity.REGION_DIRECTOR.equals(aFilteringEntity)?"Region":"");

		List<BCiMeineAnfragePortletDataRowOTO> rows = new ArrayList<>();
		for (BCnMeineAnfragePreselectionType preselection : BCnMeineAnfragePreselectionType.values()) {
			rows.add(countPortletRow(preselection, aFilteringEntity, aSecondComponentValue));
		}
		portletDataOTO.setRows(rows);
		return portletDataOTO;

	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.VIEW_ANFRAGE_LIST)
	public BCiMeineAnfragePortletBasicInfoOTO getPortletBasicInfo() {

		BCnBenutzerRolle currentBenutzerRole = getSessionBenutzer().getCurrentBenutzerRole();
		LinkedList<BCnMeineAnfragePortletFilteringEntity> listAllowedFilteringEntities = anfrageTOHelper.fillAllowedFilteringEntitiesForUserRolle(
				new LinkedList<>(),
				currentBenutzerRole);
		LinkedList<BCiKeyValueOTO<String, String>> filteringEntities = anfrageTOHelper.convertAllowedFilteringEntitiesForUserRolle(
				new LinkedList<>(),
				listAllowedFilteringEntities);

		BCnPermissionLevel firstComponentPermission = BCnPermissionLevel.ENABLED;
		List<BCigdKeyValueOTO<BCnMeineAnfragePortletFilteringEntity, BCnPermissionLevel>> secondComponentPermissions = new ArrayList<>();
		anfrageTOHelper.fillSecondComponentPermissions(secondComponentPermissions, listAllowedFilteringEntities);

		BCnMeineAnfragePortletFilteringEntity defaultValueForFirstComponent;
		BCigdKeyValueOTO<String, String> defaultValueForSecondComponent = null;

		switch (currentBenutzerRole) {
		case DISTRICT_DIRECTOR:
			/////////////////////////////////////////////////////////
			// Processing for DL = DISTRICT_DIRECTOR
			/////////////////////////////////////////////////////////

			// First component default value is Distrikt
			defaultValueForFirstComponent = BCnMeineAnfragePortletFilteringEntity.DISTRICT_DIRECTOR;
			firstComponentPermission = BCnPermissionLevel.HIDDEN;
			// Second component default value is Distrikt that the user is responsible for.
			// In the case he is responsible for more than 1 district, the system preselects the district with the lowest code
			List<BCcBenutzerVerantwortlichFuerDistriktEO> allBenutzerDistrikt = regionDistrictCore.findAllBenutzerDistrikt(getSessionBenutzer().getIdBenutzer());

			List<BCiDistriktOTO> distriktOTOList = new ArrayList<>();
			allBenutzerDistrikt.forEach(distrikt -> distriktOTOList.add(adminTOHelper.fillDistrictOTO(new BCcgdDistriktOTO(), distrikt)));
			distriktOTOList.sort(Comparator.comparing(BCiDistriktTO::getIdDistrikt));
			Iterator<BCiDistriktOTO> iteratorDistrikt = distriktOTOList.iterator();
			if (iteratorDistrikt.hasNext()) {
				BCiDistriktOTO distrikt = iteratorDistrikt.next();
				defaultValueForSecondComponent = new BCcgdKeyValueOTO<>();
				defaultValueForSecondComponent.setId(String.valueOf(distrikt.getIdDistrikt()));
				defaultValueForSecondComponent.setText(distrikt.getCode());
			}
			break;
		case REGION_DIRECTOR:
			/////////////////////////////////////////////////////////
			// Processing for RGL = REGION_DIRECTOR
			/////////////////////////////////////////////////////////

			// First component default value is Region
			defaultValueForFirstComponent = BCnMeineAnfragePortletFilteringEntity.REGION_DIRECTOR;
			firstComponentPermission = BCnPermissionLevel.HIDDEN;

			// Second component default value is Region that the user is responsible for.
			// In the case he is responsible for more than 1 district, the system preselects the district with the lowest code
			List<BCcBenutzerVerantwortlichFuerRegionEO> allBenutzerRegion = regionDistrictCore.findAllBenutzerRegion(getSessionBenutzer().getIdBenutzer());

			List<BCiRegionOTO> regionOTOList = new ArrayList<>();
			allBenutzerRegion.forEach(region -> regionOTOList.add(adminTOHelper.fillRegionOTO(new BCcgdRegionOTO(), region)));
			regionOTOList.sort(Comparator.comparing(BCiRegionTO::getIdRegion));
			Iterator<BCiRegionOTO> iteratorRegion = regionOTOList.iterator();
			if (iteratorRegion.hasNext()) {
				BCiRegionOTO region = iteratorRegion.next();
				defaultValueForSecondComponent = new BCcgdKeyValueOTO<>();
				defaultValueForSecondComponent.setId(String.valueOf(region.getIdRegion()));
				defaultValueForSecondComponent.setText(region.getName());
			}
			break;
		case INTERNAL_DEPARTMENTS_READ_ONLY:
			defaultValueForFirstComponent = BCnMeineAnfragePortletFilteringEntity.INTERNAL_DEPARTMENTS_READ_ONLY;
			break;
		case INTERNAL_DEPARTMENTS_ADMIN:
			defaultValueForFirstComponent = BCnMeineAnfragePortletFilteringEntity.INTERNAL_DEPARTMENTS_ADMIN;
			break;
		case INTERNAL_DEPARTMENTS_PRAEMIEN:
			defaultValueForFirstComponent = BCnMeineAnfragePortletFilteringEntity.INTERNAL_DEPARTMENTS_PRAEMIEN;
			break;
		case SYS_ADM:
			defaultValueForFirstComponent = BCnMeineAnfragePortletFilteringEntity.SYS_ADM;
			break;
		case DEALER:
			defaultValueForFirstComponent = BCnMeineAnfragePortletFilteringEntity.DEALER;
			break;
		default:
			throw BCsExceptionFactory.illegalArgumentException("Unsupported Benutzer Rolle", null);
		}
		return anfrageTOHelper.fillPortletBasicInfo(
				new BCcgdMeineAnfragePortletBasicInfoOTO(),
				firstComponentPermission,
				new ArrayList<>(secondComponentPermissions),
				defaultValueForFirstComponent,
				defaultValueForSecondComponent,
				filteringEntities);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.VIEW_ANFRAGE_LIST)

	public BCiGridConfigurationOTO modifyMeineAnfrageGridConfiguration(
			BCnAnfrageGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration,
			BCnMeineAnfragePortletFilteringEntity aFilteringEntity,
			String aFilterValue) {

		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridConfiguration.getSimpleCriteria();
		BCcFilterBinaryCondition<String> stringFilterCondition;
		BCcFilterBinaryCondition<Boolean> booleanFilterCondition;
		BCcFilterBinaryCondition<String> benutzerRollFilterCondition;
		BCcFilterBinaryCondition<BCnAnfrageStatus> statusFilterCondition;

		switch (aViewType) {
		case DEFAULT:
		case DEALER:
		case LESEBESTAETIGUNG_OFFEN_FUR:
		case ZU_BEARBEITEN_VON:
			break;

		case VON_MEINER_ROLLE_ERSTELLT:
			stringFilterCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ERSTELLT_ROLLE,
					BCnComparisonOperator.EQUALS,
					this.getSessionBenutzer().getCurrentBenutzerRole().getText());
			booleanFilterCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.IST_STATUS_FINAL,
					BCnComparisonOperator.EQUALS,
					Boolean.FALSE);
			logicalNode.getChildList().add(stringFilterCondition);
			logicalNode.getChildList().add(booleanFilterCondition);
			break;
		case ZU_BEARBEITEN_VON_MEINER_ROLLE:
			stringFilterCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ZUSTANDIG_BENUTZER_GRP_NAME,
					BCnComparisonOperator.EQUALS, this.getSessionBenutzer().getCurrentBenutzerRole().getText()
			);
			logicalNode.getChildList().add(stringFilterCondition);
			break;
		case ZU_BEARBEITEN_VON_ROLLE_HAENDLER:
			stringFilterCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ZUSTANDIG_BENUTZER_GRP_NAME,
					BCnComparisonOperator.EQUALS,
					BCnBenutzerRolle.DEALER.getText());
			logicalNode.getChildList().add(stringFilterCondition);
			break;

		case LESEBESTAETIGUNG_OFFEN_FUR_MEINE_ROLLE:
			booleanFilterCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ZU_LESEN,
					BCnComparisonOperator.EQUALS,
					Boolean.TRUE);
			logicalNode.getChildList().add(booleanFilterCondition);
			break;

		case LESEBESTAETIGUNG_OFFEN_FUR_ROLLE_HAENDLER:
			benutzerRollFilterCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.LESEBESTAETIGUNG_FEHLT_VON,
					BCnComparisonOperator.CONTAINS,
					"*" + BCnBenutzerRolle.DEALER.getItemCode() +"*");

			logicalNode.getChildList().add(benutzerRollFilterCondition);
			break;
		case VON_MIR_UMZUSETZEN:
			stringFilterCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ZUSTANDIG_BENUTZER_GRP_NAME,
					BCnComparisonOperator.EQUALS,
					this.getSessionBenutzer().getCurrentBenutzerRole().getText());
			statusFilterCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.STATUS,
					BCnComparisonOperator.EQUALS,
					BCnAnfrageStatus.FREIGEGEBEN);
			logicalNode.getChildList().add(stringFilterCondition);
			logicalNode.getChildList().add(statusFilterCondition);
			break;
		case VON_MIR_FREIZUGEBEN:
			stringFilterCondition = BCsFilterUtils.createCondition(BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.OFFER_FREIGABE,
					BCnComparisonOperator.EQUALS, "%;" + this.getSessionBenutzer().getCurrentBenutzerRole().getText() + ";%");

			statusFilterCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.STATUS,
					BCnComparisonOperator.EQUALS,
					BCnAnfrageStatus.FREIGEGEBEN);

			logicalNode.getChildList().add(statusFilterCondition);
			logicalNode.getChildList().add(stringFilterCondition);
			break;
		default:
			throw BCsExceptionFactory.illegalArgumentException("Unsupported view type [" + aViewType + "]", null);
		}

		// ----------------------------------
		// Restrictions selected in portlet
		// ----------------------------------

		String filteringFieldName = null;
		String filteringCriteria = aFilterValue;

		// no special filtering
		if (aFilteringEntity != null) {
//		if (BCnBenutzerRolle.DEALER.equals(this.getSessionBenutzer().getCurrentBenutzerRole())) {
			if (aFilteringEntity != null && BCnMeineAnfragePortletFilteringEntity.REGION_DIRECTOR == aFilteringEntity) {
				filteringFieldName = BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.REGION;
				for (BCcRegionEO region : regionDistrictCore.getAvailableRegionList()) {
					Long idFilterRegion = Long.valueOf(aFilterValue);
					if (region.getIdRegion().equals(idFilterRegion)) {
						filteringCriteria = region.getName();
					}
				}

			}
			else if (BCnMeineAnfragePortletFilteringEntity.DISTRICT_DIRECTOR == aFilteringEntity) {
				filteringFieldName = BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.DISTRIKT;
				for (BCcDistriktEO distrikt : regionDistrictCore.getAvailableDistriktList()) {
					Long idFilterDistrikt = Long.valueOf(aFilterValue);
					if (distrikt.getIdDistrikt().equals(idFilterDistrikt)) {
						filteringCriteria = distrikt.getCodeName();
					}
				}
			}

//		}

			BCnComparisonOperator comparisonOperator = BCnComparisonOperator.EQUALS;
			if (filteringCriteria == null) {
				comparisonOperator = BCnComparisonOperator.IS_NULL;
			}

			if (filteringFieldName != null) {
				BCcFilterBinaryCondition<String> explicitCondition = BCsFilterUtils.createCondition(
						filteringFieldName,
						comparisonOperator,
						filteringCriteria);
				logicalNode.getChildList().add(explicitCondition);
			}

				BCcFilterBinaryCondition<String> explicitCondition = BCsFilterUtils.createCondition(
						BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ERSTELLT_ROLLE,
						BCnComparisonOperator.EQUALS,
						getRolleForFilteringEntity(aFilteringEntity));
				logicalNode.getChildList().add(explicitCondition);


		}

		// ----------------------------------
		// Resolve fields
		// ----------------------------------

		modifyGridConfiguration(aGridConfiguration, null, null, null);

		return aGridConfiguration;
	}

	private String getRolleForFilteringEntity(BCnMeineAnfragePortletFilteringEntity aFilteringEntity) {
		List<BCcRolleEO> rolles = benutzerDAO.getBenutzerRolleDefinition();
		Optional<BCcRolleEO> rolle = null;
		switch (aFilteringEntity) {
		case DISTRICT_DIRECTOR:
			rolle = rolles.stream().filter(r -> r.getBenutzerRolle().equals(BCnBenutzerRolle.DISTRICT_DIRECTOR)).findFirst();
			break;
		case DEALER:
			rolle = rolles.stream().filter(r -> r.getBenutzerRolle().equals(BCnBenutzerRolle.DEALER)).findFirst();
			break;
		case REGION_DIRECTOR:
			rolle = rolles.stream().filter(r -> r.getBenutzerRolle().equals(BCnBenutzerRolle.REGION_DIRECTOR)).findFirst();
			break;
		case SYS_ADM:
			rolle = rolles.stream().filter(r -> r.getBenutzerRolle().equals(BCnBenutzerRolle.SYS_ADM)).findFirst();
			break;
		case INTERNAL_DEPARTMENTS_ADMIN:
			rolle = rolles.stream().filter(r -> r.getBenutzerRolle().equals(BCnBenutzerRolle.INTERNAL_DEPARTMENTS_ADMIN)).findFirst();
			break;
		case INTERNAL_DEPARTMENTS_READ_ONLY:
			rolle = rolles.stream().filter(r -> r.getBenutzerRolle().equals(BCnBenutzerRolle.INTERNAL_DEPARTMENTS_READ_ONLY)).findFirst();
			break;
		case INTERNAL_DEPARTMENTS_PRAEMIEN:
			rolle = rolles.stream().filter(r -> r.getBenutzerRolle().equals(BCnBenutzerRolle.INTERNAL_DEPARTMENTS_PRAEMIEN)).findFirst();
			break;

		}
		if (rolle.isPresent()) {
			return rolle.get().getBezeichnung();
		}
		else {
			throw new IllegalStateException("Not valid state ");
		}
	}

	private BCiMeineAnfragePortletDataRowOTO countPortletRow(

			BCnMeineAnfragePreselectionType aPreselectionType,
			BCnMeineAnfragePortletFilteringEntity aFilteringEntity,
			String aSecondComponentValue) {
		BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();
		BCiGridConfigurationOTO gridConfiguration = this.configurationManager.loadFullConfiguration(
				BCnGridLocation.MEINE_ANFRAGE_GRID,
				aPreselectionType.getGridViewType().getProgramCode(),
				null);

		gridConfiguration = this.modifyMeineAnfrageGridConfiguration(
				aPreselectionType.getGridViewType(),
				gridConfiguration,
				aFilteringEntity,
				aSecondComponentValue);
		Long count = 0L;
		if (aPreselectionType.isWithValue())
			count = anfrageCore.getBrowseItemListCount(convertGridConfigurationOtoToDataFilterIto(
					gridConfiguration,
					aPreselectionType.getGridViewType().getProgramCode()), sessionBenutzer);

		return anfrageTOHelper.fillPortletDataRow(
				new BCcgdMeineAnfragePortletDataRowOTO(),
				aPreselectionType,
				aFilteringEntity,
				aSecondComponentValue,
				String.valueOf(count));
	}

	private BCiDataFilterITO<String> convertGridConfigurationOtoToDataFilterIto(
			final BCiGridConfigurationOTO aGridConfiguration, final String aProgramCode) {

		BCigdHdsmDataFilterITO result = new BCcgdHdsmDataFilterITO();

		result.setAdvancedCriteria(aGridConfiguration.getAdvancedCriteria());
		result.setFields(BCsBeanUtils.copyListObjects(BCcgdGridConfigFieldITO.class, aGridConfiguration.getFields()));
		result.setGridConfigCode(aProgramCode);
		result.setIdGridConfig(aGridConfiguration.getIdGridConfig());
		result.setName(aGridConfiguration.getName());
		result.setRecordCount(aGridConfiguration.getRecordCount());
		result.setSimpleCriteria(aGridConfiguration.getSimpleCriteria());
		result.setSort(BCsBeanUtils.copyListObjects(BCcgdGridConfigSortITO.class, aGridConfiguration.getSort()));
		result.setStartIndex(0);

		return result;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.VIEW_ANFRAGE_LIST)
	public String getAnfrageBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		return getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Long>) aProcessTask -> createAnfrageBrowseExport(
				aFilter,
				aProcessTask));
	}

	private Long createAnfrageBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<Long> aProcessTask) {
		final BCiAnfrageDAO anfrageDAO = getDaoManager().getAnfrageDAO();
		final BCiBenutzerDAO benutzerDAO = getDaoManager().getBenutzerDAO();
		BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();
		Long idBenutzer = benutzerDAO.getBenutzerRolle(sessionBenutzer.getCurrentBenutzerRole()).getIdRolle();
		return getDataExportExecutor().exportData(aFilter, aProcessTask,

				new BCiExportDataCommand<>() {
					@Override
					public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aExportDataFilter) {
						return anfrageDAO.getBrowseItemList(aExportDataFilter, idBenutzer);
					}

					@Override
					public Long getCount(BCiExportDataFilterITO<?> aExportDataFilter) {
						return anfrageDAO.getBrowseTotalCountOfItems(aExportDataFilter, idBenutzer);
					}
				});

	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.KULANZQUOTE_SECURITY_ACTION.VIEW_KULANZQUOTE_LIST)
	public String getKulanzquoteBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter, Integer aJahr) {
		return getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Long>) aProcessTask -> createKulanzquoteBrowseExport(
				aFilter,
				aProcessTask,
				aJahr));
	}

	private Long createKulanzquoteBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<Long> aProcessTask, Integer aJahr) {
		final BCiAnfrageDAO anfrageDAO = getDaoManager().getAnfrageDAO();
		var dataForExport = anfrageDAO.getKulanzquoteItemList(aFilter, aJahr);
		BCcgdKulanzquoteReportOTO result = new BCcgdKulanzquoteReportOTO();
		var date = Calendar.getInstance().getTime();
		result.setReportErstellt(date);
		List<Object[]> reportObjectList = new ArrayList<>();
		for (var item : dataForExport) {
			var itemObj = getKulanzquoteReportObjectArray(item);
			reportObjectList.add(itemObj);
		}

		Map<Integer, String> header = new HashMap<>();
		int count = 1;
		for (var item : aFilter.getExportedFields()) {
			header.put(count++, item.getName());
		}

		result.setBrowseExportData(reportObjectList);
		result.setHeader(header);
		result.setJahr(aJahr);

		Long docId = getDataReportExecutor().generateReport(
				kulanzquoteService,
				aProcessTask,
				() -> result);
		return docId;

	}

	private Object[] getKulanzquoteReportObjectArray(BCiKulanzquoteBrowseViewItemOTO aReportItem) {
		Object[] rptObjArr = new Object[18];
		int index = 0;

		rptObjArr[index++] = aReportItem.getActive();
		rptObjArr[index++] = aReportItem.getNeuwagenHaendler();
		rptObjArr[index++] = aReportItem.getRegion();
		rptObjArr[index++] = aReportItem.getDistrikt();
		rptObjArr[index++] = aReportItem.getDistriktLeiter();
		rptObjArr[index++] = aReportItem.getHaendlerArt();
		rptObjArr[index++] = aReportItem.getHaendlerNummer();
		rptObjArr[index++] = aReportItem.getHaendlerName();
		rptObjArr[index++] = aReportItem.getHaendlerOrt();
		rptObjArr[index++] = aReportItem.getHauptHaendlerNummer();
		rptObjArr[index++] = aReportItem.getHauptHaendlerName();
		rptObjArr[index++] = aReportItem.getHauptPoolingHaendlerNummer();
		rptObjArr[index++] = aReportItem.getHauptPoolingHaendlerName();
		rptObjArr[index++] = aReportItem.getJvz();
		rptObjArr[index++] = aReportItem.getJvzVorjahr();
		rptObjArr[index++] = aReportItem.getAnzahlKulanz();
		rptObjArr[index++] = Math.round(aReportItem.getQuote().doubleValue());

		return rptObjArr;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.VIEW_ANFRAGE_LIST)
	public List<BCiCommonString4ComboOTO> getAnfrageTypList4Combo() {
		return anfrageCore.getAnfrageTypList4Combo();
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.VIEW_ANFRAGE_LIST)
	public List<BCiCommonString4ComboOTO> getZustaendigList4Filter() {
		List<BCcRolleEO> accessRoles = benutzerDAO.getBenutzerRolleDefinition();

		List<BCiCommonString4ComboOTO> result = new ArrayList<>(accessRoles.size());

		for (BCcRolleEO rolleEO : accessRoles) {
			BCigdCommonString4ComboOTO commonString = new BCcgdCommonString4ComboOTO();
			commonString.setText(rolleEO.getBezeichnung());
			result.add(0, commonString);

		}

		return result;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.VIEW_ANFRAGE_LIST)
	public List<BCiCommonString4ComboOTO> getErstelltVonList4Filter() {
		List<BCcRolleEO> accessRoles = benutzerDAO.getBenutzerRolleDefinition();
		List<BCiCommonString4ComboOTO> result = new ArrayList<>(accessRoles.size());

		for (BCcRolleEO rolleEO : accessRoles) {
			BCigdCommonString4ComboOTO commonString = new BCcgdCommonString4ComboOTO();
			commonString.setText(rolleEO.getBezeichnung());
			result.add(0, commonString);

		}

		return result;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.VIEW_ANFRAGE_LIST)
	public List<BCiDistriktOTO> getDistriktList() {
		List<BCiDistriktOTO> distriktList = new ArrayList<>();
		List<BCcDistriktEO> availableDistriktList = regionDistrictCore.getAvailableDistriktList();
		availableDistriktList.forEach(distrikt -> distriktList.add(adminTOHelper.fillDistrictOTO(new BCcgdDistriktOTO(), distrikt)));
		distriktList.sort(Comparator.comparing(BCiDistriktTO::getCode));
		return distriktList;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.VIEW_ANFRAGE_LIST)
	public List<BCiRegionOTO> getRegionList() {
		List<BCiRegionOTO> regionList = new ArrayList<>();
		List<BCcRegionEO> availableRegionList = regionDistrictCore.getAvailableRegionList();
		availableRegionList.forEach(region -> regionList.add(adminTOHelper.fillRegionOTO(new BCcgdRegionOTO(), region)));
		regionList.sort(Comparator.comparing(BCiRegionTO::getName));
		return regionList;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.VIEW_ANFRAGE_LIST)
	public BCiAnfrageBasicInfoOTO getBasicInfo(BCiAnfrageBasicInfoRequestITO aRequest) {
		BCigdAnfrageBasicInfoOTO result = new BCcgdAnfrageBasicInfoOTO();
		BCcKulanzEO kulanzEntity = this.resolveKulanzEntity4Request(aRequest);

		var haendler = haendlerFacade.getHaendlerDetailHeader(kulanzEntity.getHaendler().getIdHaendler());

		BCcKulanzAnlassEO kulanzAnlass = kulanzEntity.getKulanzAnlass();

		result.setHdlGrpName(haendler.getHauptPoolingHaendlerName());

		result.setAnfrageNumberAndTyp(
				(kulanzEntity.getNummer() != null ? (kulanzEntity.getNummer() + " ") : "") + kulanzAnlass.getKulanzTyp().getBezeichnung());

		result.setIstAnfrage(kulanzEntity.getIstAnfrage());
		result.setHNummer(kulanzEntity.getHaendler().getNummer());
		result.setHaendlerName(getHaendlerFullName(kulanzEntity.getHaendler()));
		result.setIdHaendler(kulanzEntity.getHaendler().getIdHaendler());

		BCcDistriktEO gebiet = kulanzEntity.getHaendler().getDistrikt();
		if (gebiet != null) {
			result.setGebietCode(gebiet.getItemCode());
			result.setRegionCode(gebiet.getRegion() != null ? gebiet.getRegion().getItemCode() : null);
		}
		else {
			result.setGebietCode(null);
			result.setRegionCode(null);
		}

		result.setIdAnfrageAnlass(kulanzEntity.getKulanzAnlass().getIdKulanzAnlass());
		result.setIdAnfrage(kulanzEntity.getIdKulanz());
		result.setAnfrageNumber(kulanzEntity.getNummer());

		result.setAnlass(new BCcgdCommonLongAndStringOTO(kulanzAnlass.getIdKulanzAnlass(), kulanzAnlass.getBezeichnung()));

		result.setAnfrageTyp(kulanzAnlass.getKulanzTyp().getProgramCode());
		result.setStatus(kulanzEntity.getStatus());

		result.setChangeTimestamp(kulanzEntity.getChangeTimestamp());
		result.setCreateDate(kulanzEntity.getCreateDate());
		result.setCreateUserFullName(kulanzEntity.getCreateUser() != null ? StringUtils.trimWhitespace(
				kulanzEntity.getCreateUser().getNachName() + " " + kulanzEntity.getCreateUser().getVorName()) : null);
		result.setChangeDate(kulanzEntity.getCreateDate());
		result.setChangeUserFullName(StringUtils.trimWhitespace(
				kulanzEntity.getKulanzAnlass().getBenutzerAlsGeprueftDurch().getNachName() + " " + kulanzEntity.getKulanzAnlass().getBenutzerAlsGeprueftDurch().getVorName()));

		if (kulanzEntity.getBenutzerAlsVkfBearbeiter() != null) {
			result.setBearbeiter(new BCcgdCommonLongAndStringOTO(
					kulanzEntity.getBenutzerAlsVkfBearbeiter().getIdBenutzer(),
					StringUtils.trimWhitespace(
							kulanzEntity.getBenutzerAlsVkfBearbeiter().getNachName() + " " + kulanzEntity.getBenutzerAlsVkfBearbeiter().getVorName())));
		}
		else {
			result.setBearbeiter(null);
		}

		if (kulanzEntity.getBenutzerGrpAlsZustandig() != null) {

			result.setZustaendig(new BCcgdCommonLongAndStringOTO(
					kulanzEntity.getBenutzerGrpAlsZustandig().getIdRolle(),
					kulanzEntity.getBenutzerGrpAlsZustandig().getBezeichnung()));

		}
		else {
			result.setZustaendig(null);
		}

		result.setKulanzTabPermission(isKulanzSubtabAvailable(kulanzEntity)?this.rechtCore.resolvePermissionLevel(BCnPermissionLevel.ENABLED):this.rechtCore.resolvePermissionLevel(BCnPermissionLevel.DISABLED));
		result.setKulanzButtonPermission((isKulanzButtonEnabled(kulanzEntity))?this.rechtCore.resolvePermissionLevel(BCnPermissionLevel.ENABLED):this.rechtCore.resolvePermissionLevel(BCnPermissionLevel.DISABLED));

		result.setBearbeitenPermission(getBearbeitenPermissionLevel(kulanzEntity));
		result.setModifyFieldsPermission(getModifyFieldsPermissionLevel(kulanzEntity));

		return result;
	}

	private BCnPermissionLevel getBearbeitenPermissionLevel(BCcKulanzEO aKulanzEntity) {

		var currentRolle = this.getSessionBenutzer().getCurrentBenutzerRole();
		var benutzerGrpAlsZustaendig =
				aKulanzEntity.getBenutzerGrpAlsZustandig() != null ? aKulanzEntity.getBenutzerGrpAlsZustandig().getBenutzerRolle() : null;
		var anfrageAnlassBearbetungList = aKulanzEntity.getKulanzAnlass() != null
				&& aKulanzEntity.getKulanzAnlass().getKulanzAnlassBearbeitungList() != null
				? aKulanzEntity.getKulanzAnlass().getKulanzAnlassBearbeitungList()
				: null;
		var enabled = (BCnAnfrageStatus.IN_BEARBEITUNG.equals(aKulanzEntity.getStatus()) || BCnAnfrageStatus.FERTIG_ZUR_FREIGABE.equals(aKulanzEntity.getStatus()))
				&& (currentRolle.equals(benutzerGrpAlsZustaendig) || benutzerGrpAlsZustaendig == null)
				&& (anfrageAnlassBearbetungList != null && (anfrageAnlassBearbetungList.stream().anyMatch(x -> x.getBenutzerRolle().equals(
				currentRolle))));

		return enabled
				? this.rechtCore.resolvePermissionLevel(BCnPermissionLevel.ENABLED)
				: this.rechtCore.resolvePermissionLevel(BCnPermissionLevel.DISABLED);

	}

	private BCnPermissionLevel getModifyFieldsPermissionLevel(BCcKulanzEO aKulanzEntity) {

		if (this.isFieldChangeAllowed4KulanzInBearbeitung(
				aKulanzEntity.getStatus(),
				aKulanzEntity.getBenutzerGrpAlsZustandig() != null ? aKulanzEntity.getBenutzerGrpAlsZustandig().getBenutzerRolle() : null,
				aKulanzEntity.getKulanzAnlass() != null && aKulanzEntity.getKulanzAnlass().getKulanzAnlassBearbeitungList() != null
						? aKulanzEntity.getKulanzAnlass().getKulanzAnlassBearbeitungList()
						: null)) {

			return this.rechtCore.resolvePermissionLevel(BCnPermissionLevel.ENABLED);
		}
		else {
			return this.rechtCore.resolvePermissionLevel(BCnPermissionLevel.DISABLED);
		}

	}

	private String getHaendlerFullName(BCcHaendlerEO aHaendlerEO){
			return BCsCommonUtils.concatenateValues(" ", aHaendlerEO.getName1() , aHaendlerEO.getName2(), aHaendlerEO.getName3());
	}

	private boolean isKulanzSubtabAvailable(BCcKulanzEO aKulanzEntity) {
		return !getSessionBenutzer().getCurrentBenutzerRole().isHaendlerBenutzerRolle() && !aKulanzEntity.getIstAnfrage();
	}


	private boolean isKulanzButtonEnabled(BCcKulanzEO aKulanzEntity) {
		return getSessionBenutzer().getCurrentBenutzerRole().equals(BCnBenutzerRolle.SYS_ADM) ||
				(!getSessionBenutzer().getCurrentBenutzerRole().isHaendlerBenutzerRolle() && aKulanzEntity.getStatus().equals(BCnAnfrageStatus.IN_BEARBEITUNG)
				&& aKulanzEntity.getKulanzAnlass().getKulanzAnlassBearbeitungList() != null
				&& aKulanzEntity.getKulanzAnlass().getKulanzAnlassBearbeitungList().stream().anyMatch(w -> w.getBenutzerRolle().equals(getSessionBenutzer().getCurrentBenutzerRole()))
				&& aKulanzEntity.getBenutzerGrpAlsZustandig() != null
				&& aKulanzEntity.getBenutzerGrpAlsZustandig().equals(benutzerDAO.getBenutzerGrp(getSessionBenutzer().getCurrentBenutzerRole())));
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.VIEW_ANFRAGE_LIST)
	public List<BCiAnfrageCommentItemOTO> getBemerkungList(Long aIdAnfrage) {
		if (aIdAnfrage == null) {
			return new ArrayList<>(0);
		}

		BCcKulanzEO anfrageEntity = this.anfrageCore.getAnfrageFullEntity(aIdAnfrage);
		checkAccessToDetail(anfrageEntity);
		List<BCiAnfrageCommentItemOTO> result = this.anfrageCore.getBemerkungList(aIdAnfrage, getSessionBenutzer());
		return result;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.VIEW_ANFRAGE_LIST)
	public List<BCiAnfrageHistorieItemOTO> getAnfrageHistoryList(BCiAnfrageBasicInfoRequestITO aRequest) {
		if (aRequest.getIdAnfrage() == null) {
			return new ArrayList<>(0);
		}
		return this.anfrageCore.getAnfrageHistoryList(aRequest);
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.VIEW_ANFRAGE_LIST)
	public BCiAnfrageDefaultInfoOTO getAnfrageDefaultInfo() {

	BCigdAnfrageDefaultInfoOTO result = new BCcgdAnfrageDefaultInfoOTO();

	if (this.getSessionBenutzer().getCurrentBenutzerRole().isHaendlerBenutzerRolle()) {

		var haendler = benutzerDAO.getBenutzer(this.getSessionBenutzer().getIdBenutzer()).getHandler();

			BCcgdHaendlerWithNameShortInfoOTO haendlerinfo = new BCcgdHaendlerWithNameShortInfoOTO(
					getHaendlername(haendler),
				haendler.getNummer(),
				haendler.getIdHaendler());
		result.setHaendlerInfo(haendlerinfo);
	}
	else {
		result.setHaendlerInfo(null);
	}
		var isHaendler = this.getSessionBenutzer().getCurrentBenutzerRole().isHaendlerBenutzerRolle();
		result.setEmpFaengerModificationPermisssionLevel(rechtCore.resolvePermissionLevel(anfrageCore.getBemerkungEmpfaengerModificationRight(
				isHaendler)));
		result.setHaendlerFieldPermisssionLevel(rechtCore.resolveEnabledHiddenPermissionLevel(!isHaendler));
		result.setOtherFieldPermisssionLevel(rechtCore.resolveEnabledDisabledPermissionLevel(!isHaendler));

	return result;
	}

	private String getHaendlername(BCcHaendlerEO aHaendlerEO) {
		String haendlerName = (aHaendlerEO.getName1().trim() + " "
				+ aHaendlerEO.getName2().trim() + " "
				+ aHaendlerEO.getName3().trim()).trim();
		return haendlerName;
	}

	private void checkAccessToDetail(final BCcKulanzEO aKulanzEntity) {

		if (getSessionBenutzer().getCurrentIdHaendler() != null) {
			var allowed = aKulanzEntity.getKulanzAnlass().getWerKannSehen().equals(BCnAdminInternAllClassification.ALL);
			if (!allowed) {
				throw localizableException(BCsLocalizator.getText(BCsResourceManagementUtils.createDummyResourceKey(
						"$$Sie können Kulanzen nur für die Händler aus Ihren Gebieten/Regionen erstellen/sehen.##")), null, BCnMessageType.WARNING);
			}
		}
	}

	private BCcKulanzEO resolveKulanzEntity4Request(final BCiAnfrageBasicInfoRequestITO aRequest) {
		BCcKulanzEO kulanzEntity;
		if (aRequest.getIdAnfrage() == null) {
			BCcKulanzAnlassEO kulanzAnlassEntity = this.anfrageAnlassCore.getAnfrageAnlassEntity(aRequest.getAnlass().getId());

			BCcKulanzAnlassLoesungEO kulanzAnlassLoesung = null;
			if (!CollectionUtils.isEmpty(kulanzAnlassEntity.getKulanzAnlassLoesungList())) {
				kulanzAnlassLoesung = kulanzAnlassEntity.getKulanzAnlassLoesungList().stream().filter(BCcKulanzAnlassLoesungEO::getIstDefault).findFirst().orElse(
						null);
			}

			kulanzEntity = new BCcKulanzEO();
			kulanzEntity.setHaendler(this.haendlerCore.getHaendler(aRequest.getIdHaendler()));
			kulanzEntity.setKulanzAnlass(kulanzAnlassEntity);
			kulanzEntity.setStatus(BCnAnfrageStatus.IN_BEARBEITUNG);
			kulanzEntity.setBenutzerGrpAlsZustandig(this.benutzerDAO.getBenutzerRolle(getSessionBenutzer().getCurrentBenutzerRole()));

			kulanzEntity.setKulanzAnlassLoesung(kulanzAnlassLoesung);
			kulanzEntity.setIstAnfrage(aRequest.getIstAnfrage() != null ? aRequest.getIstAnfrage() : true);

			if (BCnAnfrageStatus.UMGESETZT.equals(kulanzEntity.getStatus()) || BCnAnfrageStatus.ABGELEHNT.equals(kulanzEntity.getStatus())
					|| BCnAnfrageStatus.GELOESCHT.equals(kulanzEntity.getStatus())) {
				kulanzEntity.setIstNeuFuerAdmin(false);
			}
			else {
				kulanzEntity.setIstNeuFuerAdmin(true);
			}

		}
		else {
			kulanzEntity = this.anfrageCore.getAnfrageFullEntity(aRequest.getIdAnfrage());
		}

		return kulanzEntity;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.MODIFY_ANFRAGE)
	public BCiAnfrageUniquenessInfoOTO checkKulanzDuplicity(final BCiAnfrageSaveInfoITO aData) {
		BCcKulanzEO kulanzEO = this.resolveKulanzEntity4Request(aData);
		return this.anfrageCore.checkKulanzDuplicity(aData, kulanzEO);
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.VIEW_ANFRAGE_LIST)
	public List<Integer> getKulanzQuoteJahrCombo() {
		return anfrageCore.getKulanzQuoteJahrCombo();
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.VIEW_ANFRAGE_LIST)
	public BCiKulanzTabInfoOTO getKulanzInfo(BCiKulanzTabInfoITO aRequest) {

		BCigdKulanzTabInfoOTO result = new BCcgdKulanzTabInfoOTO();
		BCcKulanzEO kulanzEntity = this.resolveKulanzEntity4Request(aRequest);
		result.setFreigabeList(getFreigabeList(kulanzEntity, aRequest.getAnlass()));
		result.setLoesung(kulanzEntity.getLoesung());
		BCcKulanzAnlassLoesungEO kulanzAnlassLoesung = kulanzEntity.getKulanzAnlassLoesung();
		if (kulanzAnlassLoesung != null) {
			BCigdAnfrageLoesungItemOTO anfrageLoesungItemOTO = new BCcgdAnfrageLoesungItemOTO();
			anfrageLoesungItemOTO.setId(kulanzAnlassLoesung.getIdKulanzAnlassLoesung());
			anfrageLoesungItemOTO.setBeschreibung(kulanzAnlassLoesung.getBeschreibung());
			anfrageLoesungItemOTO.setText(kulanzAnlassLoesung.getBezeichnung());
			result.setKulanzAnlassLoesung(anfrageLoesungItemOTO);
		}
		else {
			result.setKulanzAnlassLoesung(null);
		}
		return result;
	}

	private List<BCiAnfrageFreigabeItemOTO> getFreigabeList(BCcKulanzEO aKulanzEntity, BCiCommonLongAndStringITO aAnlass) {
		BCcKulanzAnlassEO kulanzAnlassEntity = aKulanzEntity.getKulanzAnlass();
		boolean isDefaultFreigabeRequired = false;

		if (aAnlass != null && aAnlass.getId() != null
				&& kulanzAnlassEntity.getIdKulanzAnlass().compareTo(aAnlass.getId()) != 0) {

			if (!this.isFieldChangeAllowed4KulanzInBearbeitung(
					aKulanzEntity.getStatus(),
					aKulanzEntity.getBenutzerGrpAlsZustandig() != null ? aKulanzEntity.getBenutzerGrpAlsZustandig().getBenutzerRolle() : null,
					aKulanzEntity.getKulanzAnlass() != null && aKulanzEntity.getKulanzAnlass().getKulanzAnlassBearbeitungList()!= null ? aKulanzEntity.getKulanzAnlass().getKulanzAnlassBearbeitungList(): null
			)) {
				throw illegalStateException("Unsupported state for changing of Anlass.", null);
			}

			kulanzAnlassEntity = this.anfrageAnlassCore.getAnfrageAnlassEntity(aAnlass.getId());
			isDefaultFreigabeRequired = true;
		}
		// *****************************
		if (getSessionBenutzer().getCurrentBenutzerRole().isHaendlerBenutzerRolle()) {
			return (new ArrayList<>(0));
		}
		else {
			return (this.anfrageCore.getFreigabeList(aKulanzEntity, isDefaultFreigabeRequired, kulanzAnlassEntity, getSessionBenutzer()));
		}
	}

	private boolean isFieldChangeAllowed4KulanzInBearbeitung(
			final BCnAnfrageStatus aKulanzStatus,
			final BCnBenutzerRolle aBenutzerGrpAlsZustaendig,
			final List<BCcRolleEO>  aKulanzAnlassBearbetungList) {

		var currentRolle = this.getSessionBenutzer().getCurrentBenutzerRole();
		var allowed = BCnAnfrageStatus.IN_BEARBEITUNG.equals(aKulanzStatus)
                && (
                (( aBenutzerGrpAlsZustaendig != null
                        && currentRolle.equals(aBenutzerGrpAlsZustaendig))

        ))
				&& (aKulanzAnlassBearbetungList != null && (aKulanzAnlassBearbetungList.stream().anyMatch(x-> x.getBenutzerRolle().equals(currentRolle))))
				;

	return allowed;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.MODIFY_ANFRAGE)
	public  List<BCiLocalizedEnumOTO> getStatusList4StatusChangeDialog(BCiAnfrageBasicInfoRequestITO aRequest) {
		BCcKulanzEO kulanzEntity = this.resolveKulanzEntity4Request(aRequest);

		if (aRequest.getIstAnfrage() != null)
			kulanzEntity.setIstAnfrage(aRequest.getIstAnfrage());

		List<BCnAnfrageStatus> statusList4Status = getStatusList4Status(kulanzEntity);
		List<BCiLocalizedEnumOTO> statusLocalizedList = statusList4Status.stream().map(BCsLocalizedEnumUtils::initializeLocalizedEnumOTO).sorted(
				BCsLocalizedEnumListComparator.LOCALIZED_ENUM_COMPARATOR).collect(Collectors.toList());

		return statusLocalizedList;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.MODIFY_ANFRAGE)
	public List<BCiCommonLongAndStringOTO> getZustaendigList4StatusChangeDialog(final BCiAnfrageStatusInfoITO aRequest) {
		BCcKulanzEO kulanzEntity = this.resolveKulanzEntity4Request(aRequest);
		checkAccessToDetail(kulanzEntity);

		if (getSessionBenutzer().getCurrentBenutzerRole().isHaendlerBenutzerRolle()) {
			if (BCnAnfrageStatus.IN_BEARBEITUNG.equals(aRequest.getStatus())
					|| BCnAnfrageStatus.IN_BEARBEITUNG.equals(kulanzEntity.getStatus())) {
				List<BCiCommonLongAndStringOTO> result = new ArrayList<>();

				result.add(
						0,
						BCsTOFactoryUtils.createLongAndStringOTO(
								ID_BENUTZER_GRP_FUER_HDL__HDL,
								BCsLocalizator.getText(BCnBenutzerRolle.DEALER.getLocalizationKey())));

				var kaZustDefault = kulanzEntity.getKulanzAnlass().getBenutzerGrpAlsZustDefault();
				result.add(
						1,
						BCsTOFactoryUtils.createLongAndStringOTO(
								kaZustDefault.getIdRolle(),
								BCsLocalizator.getText(kaZustDefault.getBenutzerRolle().getLocalizationKey())));

				return result;

			}
			return Collections.emptyList();
		}
		else if (BCnAnfrageStatus.IN_BEARBEITUNG.equals(aRequest.getStatus())) {

			var accessRoles = kulanzEntity.getKulanzAnlass().getKulanzAnlassBearbeitungList();
			List<BCiCommonLongAndStringOTO> result = new ArrayList<>();
			for (var ar : accessRoles) {
				result.add(BCsTOFactoryUtils.createLongAndStringOTO(ar.getIdRolle(), ar.getBezeichnung()));
			}

			return result;
		}

		else if (BCnAnfrageStatus.FREIGEGEBEN.equals(aRequest.getStatus())) {
			BCcRolleEO userRoleAsZustaendigForFreigegeben = this.getUserRoleAsZustaendigForFreigegeben(kulanzEntity.getKulanzAnlass());

			return Stream.of(BCsTOFactoryUtils.createLongAndStringOTO(
					userRoleAsZustaendigForFreigegeben.getIdRolle(),
					userRoleAsZustaendigForFreigegeben.getBezeichnung())).collect(Collectors.toList());
		}
		else {
			return Collections.emptyList();
		}

	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.MODIFY_ANFRAGE)
	public List<BCiCommonLongAndStringOTO> getBearbeiterList(final BCiAnfrageBasicInfoRequestITO aRequest) {
		BCcKulanzEO kulanzEntity = this.resolveKulanzEntity4Request(aRequest);
		this.checkAccessToDetail(kulanzEntity);
		//TODO clarifying with Emil

		return benutzerDAO.getBenutzerItemList(BCsFilterUtils.createFilter()).stream().map(item-> BCsTOFactoryUtils.createLongAndStringOTO(item.getIdBenutzer(),item.getNachname() + " " + item.getVorname())).collect(Collectors.toList());
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.MODIFY_ANFRAGE)
	public BCiAnfrageBemerkungInfoOTO getAnfrageBemerkungInfo(Long aIdAnfrage) {

		var anfrageEntity = this.anfrageCore.getAnfrageFullEntity(aIdAnfrage);
		BCcKulanzAnlassEO kulanzAnlass = anfrageEntity.getKulanzAnlass();

		BCigdAnfrageBemerkungInfoOTO result = new BCcgdAnfrageBemerkungInfoOTO();

		//result.setBereich(kulanzAnlass.getBereich());
		result.setAnlass(BCsTOFactoryUtils.createLongAndStringOTO(kulanzAnlass.getIdKulanzAnlass(), kulanzAnlass.getBezeichnung()));
		result.setAnfrageTyp(kulanzAnlass.getKulanzTyp().getProgramCode());
		result.setIdAnfrage(anfrageEntity.getIdKulanz());
		result.setEmpfaengerModificationPermission(this.rechtCore.resolvePermissionLevel(anfrageCore.getBemerkungEmpfaengerModificationRight(getSessionBenutzer().getCurrentBenutzerRole().isHaendlerBenutzerRolle())));
		result.setHaendlerFieldModificationPermission(this.rechtCore.resolveEnabledDisabledPermissionLevel(getSessionBenutzer().getCurrentIdHaendler()== null));
		result.setOtherModificationPermission(this.rechtCore.resolveEnabledDisabledPermissionLevel(getSessionBenutzer().getCurrentIdHaendler()== null));

		var hInfo = this.haendlerCore.getHaendlerWithNameShortInfoAccLike(anfrageEntity.getHaendler().getNummer(), true,anfrageEntity.getHaendler().getIdHaendler());
		result.setHaendlerInfo(CollectionUtils.isEmpty(hInfo) ? null : hInfo.get(0));

		return result;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.MODIFY_ANFRAGE)
	public List<BCiCommonLongAndStringOTO> getExistingAnfrageForCombo(String aAnfrageLike) {
		return anfrageCore.getExistingAnfrageForCombo(aAnfrageLike);

	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.MODIFY_ANFRAGE)
	public List<BCiAnfrageLoesungItemOTO> getAnfrageAnlassLoesungList4Combo(
			Long aIdAnfrageAnlassLoesung,
			Long aIdAnfrageAnlass,
			BCnAnfrageAnlassLoesungTyp aTyp) {
		return this.anfrageAnlassCore.getAnfrageAnlassLoesungList4Combo(aIdAnfrageAnlassLoesung, aIdAnfrageAnlass, aTyp);
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.VIEW_ANFRAGE_LIST)
	public List<BCiAnfrageAnlassComboOTO> getAnlassListCombo(BCnAnfrageTypProgramCode aAnfrageTyp) {
		BCcRolleEO rolleEO = benutzerDAO.getBenutzerGrp(getSessionBenutzer().getCurrentBenutzerRole());

		return anfrageCore.getAnlassList4Combo(getSessionBenutzer().getCurrentBenutzerRole().equals(BCnBenutzerRolle.SYS_ADM)?null: rolleEO.getIdRolle(), aAnfrageTyp);
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.VIEW_ANFRAGE_LIST)
	public List<BCiLocalizedEnumOTO> getAnfrageTypList4ComboNewAnfrage() {
		List<BCiLocalizedEnumOTO> resultList = new ArrayList<>();

		for (BCcKulanzTypEO kulanzTypEO : anfrageCore.getAnfrageTypEntityList()) {

			resultList.add(BCsLocalizedEnumUtils.initializeLocalizedEnumOTO(kulanzTypEO.getProgramCode()));
		}

		resultList.sort(BCsLocalizedEnumListComparator.LOCALIZED_ENUM_COMPARATOR);

		return resultList;
	}


	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.VIEW_ANFRAGE_LIST)
	public List<BCiCommonLongAndStringOTO> getDefaultCommentUserGroups(Long aIdAnfrageAnlass) {
		if (getSessionBenutzer().getCurrentBenutzerRole().isHaendlerBenutzerRolle()) {
			return this.anfrageCore.getBenutzerGrpList4Combo(this.getUserRoleHaendlerArray4EmpfaengerListe(aIdAnfrageAnlass));
		}
		return Collections.emptyList();
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.VIEW_ANFRAGE_LIST)
	public List<BCiCommonLongAndStringOTO> getCommentUserGroups(BCnAdminInternAllClassification aClassification, Long aIdAnfrageAnlass) {
		return this.anfrageCore.getBenutzerGrpList4Combo(this.getUserRoleArray4EmpfaengerListe(aClassification, aIdAnfrageAnlass));
	}


	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.MODIFY_ANFRAGE)
	public BCiAnfrageInsertInfoOTO saveAnfrageBemerkung(final BCiAnfrageInfoITO aData) {

		BCcKulanzEO kulanzEntity = this.resolveKulanzEntity4Request(aData);

		if (aData.getIdAnfrage()== null)
			createDeafultEinzelfreigabe(kulanzEntity);

		BCiAnfrageInsertInfoOTO result;

		if (aData.getIdAnfrage()== null) {

			if (aData.getStatus() == null) {
				throw localizableException(
						BCsLocalizator.getText(BCsResourceManagementUtils.createDummyResourceKey("$$You have to select Status.##")),
						BCnMessageType.WARNING);
			}

			kulanzEntity.setStatus(aData.getStatus());
			BCnAnfrageStatus status = kulanzEntity.getStatus();
			this.defineAnfrage(aData, kulanzEntity);

			Long idKulanz = this.anfrageCore.insertKulanz(kulanzEntity);

			saveNewAnfrageBemerkungen(aData, kulanzEntity);

			result = postProcessKulanzInsert(idKulanz, null, kulanzEntity, status);
		}
		else {
			saveNewAnfrageBemerkungen(aData, kulanzEntity);

			result = new BCcgdAnfrageInsertInfoOTO();

			((BCigdAnfrageInsertInfoOTO) result).setIdKulanz(kulanzEntity.getIdKulanz());
			((BCigdAnfrageInsertInfoOTO) result).setMessage(null);
		}

		return result;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.MODIFY_ANFRAGE)
	public Long insertComment(final BCiAnfrageCommentInfoITO aComment) {
		var commentId = insertComment(aComment, false);

		return commentId;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.MODIFY_ANFRAGE)
	public List<BCiLocalizedEnumOTO> getSichtbarFuerList() {
		List<BCiLocalizedEnumOTO> resultList = new ArrayList<>();

		resultList.add(BCsLocalizedEnumUtils.initializeLocalizedEnumOTO(BCnAdminInternAllClassification.ALL));
		resultList.add(BCsLocalizedEnumUtils.initializeLocalizedEnumOTO(BCnAdminInternAllClassification.INTERN));
		resultList.sort(BCsLocalizedEnumListComparator.LOCALIZED_ENUM_COMPARATOR);
		return resultList;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.MODIFY_ANFRAGE)
	public List<BCiCommonLongAndStringOTO> getBenutzerGrp4Freigabe() {
		return this.anfrageCore.getListOfWorkflowBenutzerGrpIdAndName();
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.MODIFY_ANFRAGE)
	public String getAnfrageNumber(){
		return anfrageCore.getAnfrageNumber();
	}

	private BCnBenutzerRolle[] getUserRoleArray4EmpfaengerListe(
			final BCnAdminInternAllClassification aClassification,
			Long aIdAnfrageAnlass) {


		if (BCnAdminInternAllClassification.ADMIN.equals(aClassification)) {
			return new BCnBenutzerRolle[] {
					BCnBenutzerRolle.INTERNAL_DEPARTMENTS_ADMIN,BCnBenutzerRolle.INTERNAL_DEPARTMENTS_PRAEMIEN
			};
		}
		else if (BCnAdminInternAllClassification.INTERN.equals(aClassification)) {

			return new BCnBenutzerRolle[] {
					BCnBenutzerRolle.INTERNAL_DEPARTMENTS_ADMIN, BCnBenutzerRolle.INTERNAL_DEPARTMENTS_READ_ONLY,
					BCnBenutzerRolle.DISTRICT_DIRECTOR, BCnBenutzerRolle.REGION_DIRECTOR
			};
		}
		else {
			// classification ALL (the only visible for HDL) - if HDL
			if (this.getSessionBenutzer().getCurrentBenutzerRole().isHaendlerBenutzerRolle()) {
				return getUserRoleHaendlerArray4EmpfaengerListe(aIdAnfrageAnlass);
			}
			else {
				//All
				return new BCnBenutzerRolle[] {
						BCnBenutzerRolle.INTERNAL_DEPARTMENTS_ADMIN,BCnBenutzerRolle.INTERNAL_DEPARTMENTS_PRAEMIEN, BCnBenutzerRolle.INTERNAL_DEPARTMENTS_READ_ONLY,
						BCnBenutzerRolle.DEALER, BCnBenutzerRolle.REGION_DIRECTOR, BCnBenutzerRolle.DISTRICT_DIRECTOR
				};
			}
		}
	}

	private BCnBenutzerRolle[] getUserRoleHaendlerArray4EmpfaengerListe(Long aIdAnfrageAnlass) {
		List<BCnBenutzerRolle> bList = new ArrayList<>();
		BCcKulanzAnlassEO ka = anfrageAnlassCore.getKulanzAnlassEntity(aIdAnfrageAnlass);
		if (!CollectionUtils.isEmpty(ka.getKulanzAnlassBearbeitungList())) {
			for (var b : ka.getKulanzAnlassBearbeitungList()) {
				bList.add(BCnBenutzerRolle.findItem(b.getItemCode()));
			}
		}
		return bList.toArray(BCnBenutzerRolle[]::new);
	}

	private BCiAnfrageInsertInfoOTO postProcessKulanzInsert(
			Long aIdKulanz,
			//List<BCiKulanzBezugItemITO> aBezugList,
			Boolean aIsUpdateFreigabeRequired,
			BCcKulanzEO aKulanzEntity,
			BCnAnfrageStatus aStatus) {

		if (aStatus != null) {

			// we need to send also Bezug-list to recalculate Wertigkeit correctly - but all items have already been processed in the previous
			// logic - that's why we simply mark them as UNCHANGED
			//List<BCiKulanzBezugItemITO> bezugList = aBezugList;
//			if (!CollectionUtils.isEmpty(bezugList)) {
//				bezugList.stream().forEach(bezugItem -> ((BCigdKulanzBezugItemITO) bezugItem).setObjectState(BCnListItemState.UNCHANGED));
//			}

			BCigdAnfrageSaveInfoITO request = new BCcgdAnfrageSaveInfoITO();

			request.setAnlass(aKulanzEntity.getKulanzAnlass() != null ? BCsTOFactoryUtils.createLongAndStringITO(
					aKulanzEntity.getKulanzAnlass().getIdKulanzAnlass(),
					aKulanzEntity.getKulanzAnlass().getBezeichnung()) : null);
			request.setBearbeiter(aKulanzEntity.getBenutzerAlsVkfBearbeiter() != null ? BCsTOFactoryUtils.createLongAndStringITO(
					aKulanzEntity.getBenutzerAlsVkfBearbeiter().getIdBenutzer(),
					aKulanzEntity.getBenutzerAlsVkfBearbeiter().getNachName()) : null);
			request.setBemerkungList(new ArrayList<>());
			request.setChangeTimestamp(aKulanzEntity.getChangeTimestamp());
			request.setFreigabeList(new ArrayList<>());
			request.setIdHaendler(aKulanzEntity.getHaendler() != null ? aKulanzEntity.getHaendler().getIdHaendler() : null);
			request.setIdAnfrage(aKulanzEntity.getIdKulanz());
			request.setBezugList(null);

			request.setStatus(aStatus);

			request.setZustaendig(aKulanzEntity.getBenutzerGrpAlsZustandig() != null ? BCsTOFactoryUtils.createLongAndStringITO(
					aKulanzEntity.getBenutzerGrpAlsZustandig().getIdRolle(),
					aKulanzEntity.getBenutzerGrpAlsZustandig().getItemCode()) : null);
			request.setIsUpdateFreigabeRequired(aIsUpdateFreigabeRequired);
			request.setIstAnfrage(aKulanzEntity.getIstAnfrage());
			request.setLoesung(aKulanzEntity.getLoesung());
			request.setKulanzAnlassLoesung(aKulanzEntity.getKulanzAnlassLoesung() != null ? BCsTOFactoryUtils.createLongAndStringITO(
					aKulanzEntity.getKulanzAnlassLoesung().getIdKulanzAnlassLoesung(),
					aKulanzEntity.getKulanzAnlassLoesung().getBezeichnung()) : null);
//			request.setBezugList(bezugList);

   			this.updateKulanz(request);
		}

		String emailError = null;
		//TODO:  Enable it when complete info is received.
//		if (!aKulanzEntity.getIstAnfrage()) {
//			BCiAnfrageEmailNotificationTO emailNotification = BCsAnfrageFacadeHelper.initializeEmailNotification();
//
//			try {
//				this.anfrageEmailService.sendEmail(aKulanzEntity, emailNotification);
//			}
//			catch (Exception e) {
//				emailError = BCsLocalizator.getText(createDummyResourceKey("$$It was not possible to send informative email when the Kulanzantrag was changed - please, do it manualy.##"));
//				this.getLog().error(emailError, e);
//			}
//		}

		BCigdAnfrageInsertInfoOTO result = new BCcgdAnfrageInsertInfoOTO();
		result.setIdKulanz(aIdKulanz);
		result.setMessage(emailError);

		return result;
	}

	private BCiAnfrageUpdateOTO updateKulanz(final BCiAnfrageSaveInfoITO aData)
	{

		//BCiKulanzEmailNotificationTO emailNotification = BCsKulanzFacadeHelper.initializeEmailNotification();


		BCiAnfrageSaveInfoITO data = aData;
		BCcKulanzEO kulanzEntity = this.resolveKulanzEntity4Request(data);

		BCigdAnfrageUpdateOTO updateOto = new BCcgdAnfrageUpdateOTO();
		updateOto.setOldStatus(kulanzEntity.getStatus());
		updateOto.setIdKulanz(kulanzEntity.getIdKulanz());
		updateOto.setNewStatus(data.getStatus());
		updateOto.setKulanzTypProgramCode(kulanzEntity.getKulanzAnlass().getKulanzTyp().getProgramCode());

		if (aData.getIstAnfrage() != null)
			kulanzEntity.setIstAnfrage(aData.getIstAnfrage());

		if (getSessionBenutzer().getCurrentBenutzerRole().isHaendlerBenutzerRolle()) {
			data = BCsAnfrageFacadeHelper.transformAnfrageInsertInfoIto(data, kulanzEntity);
		}


		kulanzEntity.setChangeTimestamp(data.getChangeTimestamp());

		this.defineKulanz(data, kulanzEntity);
		this.turnAnfrageToKulanz(kulanzEntity);
		this.anfrageCore.updateKulanz(kulanzEntity); // to get ID in insert mode

		this.defineAnfrageDetails(data, kulanzEntity);

		BCiAnfrageEmailNotificationTO emailNotification = BCsAnfrageFacadeHelper.initializeEmailNotification();
		String emailError = sendEmailsForKulanz(kulanzEntity, aData, updateOto, emailNotification);
		// if status is being switched from In Bearbeitung to Fertig zur Freigabe, user can decide to update also
		// his Einzelfreigabe by switching the status - the following lines take care of this update of Freigabe
		if (BCnAnfrageStatus.IN_BEARBEITUNG.equals(updateOto.getOldStatus())
				&& BCnAnfrageStatus.FERTIG_ZUR_FREIGABE.equals(data.getStatus())
				&& data.getIsUpdateFreigabeRequired()
				&& !CollectionUtils.isEmpty(kulanzEntity.getKulanzEinzelfreigabeList())) {

			Optional<BCcKulanzEinzelfreigabeEO> einzelfreigabeEntityOptional = kulanzEntity.getKulanzEinzelfreigabeList()
					.stream()
					.filter(item -> item.getBenutzerGrp().getBenutzerRolle().equals(this.getSessionBenutzer().getCurrentBenutzerRole()))
					.findFirst();

			if (einzelfreigabeEntityOptional.isPresent()) {
				BCcKulanzEinzelfreigabeEO einzelfreigabeEntity = einzelfreigabeEntityOptional.get();

				this.anfrageCore.updateEinzelfreigabeValue(
						kulanzEntity.getStatus(),
						einzelfreigabeEntity,
						BCnTrueFalseUndefined.TRUE,
						this.getSessionBenutzer().getIdBenutzer(),
						einzelfreigabeEntity.getChangeTimestamp());

				kulanzEntity.setOffeneFreigabe(this.anfrageCore.getOffeneFreigabeText(kulanzEntity));
				this.anfrageCore.updateKulanz(kulanzEntity);
			}
		}

//		// if all Freigaben are acquired in the status "Fertig zur Freigabe" and the user does not have
//		// access to the status dialog, change the status to Freigegeben automatically
//		if (this.isAutomaticStatusChangeToFreigegebenAllowed(kulanzEntity)
//				&& !this.isStatusDialogAccessible(kulanzEntity,aData)
//				&& BCnKulanzStatus.FERTIG_ZUR_FREIGABE.equals(data.getStatus())
//				&& BCnKulanzStatus.FERTIG_ZUR_FREIGABE.equals(kulanzHistoricalPhoto.getStatus())) {
//
//			BCiKulanzInfoITO kulanzData = resolveKulanzUpdateRequestForFreigegeben(kulanzEntity);
//			this.updateKulanz(kulanzData, BCsKulanzFacadeHelper.initializeModificationSettings(true, aSettings.getOperationType()), false);
//		}
//
//		if (aStartAutomaticIncentiveProcess) {
//			this.aktionsmatrixMatchCheckAndAntragSyncCore.triggerForSaveAnfrage(kulanzEntity);
//		}

		updateOto.setError(emailError);

		return updateOto;
	}



	private void defineAnfrageDetails(
			final BCiAnfrageSaveInfoITO aData,
			final BCcKulanzEO aKulanzEntity) {

		this.processComments(aKulanzEntity, aData.getBemerkungList());
		this.processFreigaben(aKulanzEntity, aData);

		if (this.isFieldChangeAllowed4KulanzInBearbeitung(
				aKulanzEntity.getStatus(),
				aKulanzEntity.getBenutzerGrpAlsZustandig()!= null?  aKulanzEntity.getBenutzerGrpAlsZustandig().getBenutzerRolle() : null,
		    aKulanzEntity.getKulanzAnlass() != null &&
						aKulanzEntity.getKulanzAnlass().getKulanzAnlassBearbeitungList()!= null ? aKulanzEntity.getKulanzAnlass().getKulanzAnlassBearbeitungList(): null)) {
			this.anfrageCore.processBezuege(aKulanzEntity, aData.getBezugList());
		}
		if (!aKulanzEntity.getIstAnfrage() && CollectionUtils.isEmpty(aData.getFreigabeList())) {
			this.checkKulanzCorrectness(aKulanzEntity, aData.getFreigabeList());
		}
	}

	private void checkKulanzCorrectness(final BCcKulanzEO aKulanzEntity,final List<BCiAnfrageFreigabeItemITO> aFreigabeList) {
		if (aKulanzEntity.getIstAnfrage())
			return;

		if (BCnAnfrageStatus.FERTIG_ZUR_FREIGABE.equals(aKulanzEntity.getStatus())
				|| BCnAnfrageStatus.FREIGEGEBEN.equals(aKulanzEntity.getStatus())
				|| BCnAnfrageStatus.UMGESETZT.equals(aKulanzEntity.getStatus())) {

			if (aKulanzEntity.getLoesung() == null) {
				throw localizableException(
						BCsLocalizator.getText(createDummyResourceKey("$$kulanz.exc.notFilledMandatoryFields.text||Exception thrown in case when the Kulanz has a status >= Fertig zur Freigabe and Loesung field is not filled.##")),
						null,
						BCnMessageType.WARNING);
			}
		}

//		if (aKulanzEntity.getKulanzEinzelfreigabeList().size() == 0 && aFreigabeList.size() != 0) {
//			throw localizableException(BCsLocalizator.getText(createDummyResourceKey("$$kulanz.exc.noEinzelfreigabe.text||User wants to save Kulanz where no Einzelfreigabe is attached|You have to add some Einzelfreigabe to the Kulanz.##")), null, BCnMessageType.WARNING);
//		}
	}

	private String sendEmailsForKulanz(
			BCcKulanzEO aKulanzEntity,
			BCiAnfrageSaveInfoITO aData,
			BCiAnfrageUpdateOTO aHistoricData,
			BCiAnfrageEmailNotificationTO aEmailNotification) {
		String emailError = null;

		if (!aKulanzEntity.getIstAnfrage()) {
			// final checks before sending emails and commit
			this.checkStateChangeAndPrepareEmails(aKulanzEntity, aData,aHistoricData, aEmailNotification);

//			if (aEmailNotification.getNotificationTypeList().contains(BCnAnfrageEmailNotificationType.FS_AG)) {
//				try {
//					this.fsAgKulanzEmailService.sendEmail(aKulanzEntity);
//				}
//				catch (Exception e) {
//					emailError =BCsLocalizator.getText(createDummyResourceKey("$$Es war nicht möglich informative Email zur Kulanzänderung zu senden. Bitte informieren Sie entsprechenden Personen manuell.##"));
//
//					//It was not possible to send informative email about the goodwill change. Please inform the relevant persons manually.
//					this.getLog().error(emailError, e);
//				}
//				aEmailNotification.getNotificationTypeList().remove(BCnAnfrageEmailNotificationType.FS_AG);
//			}
//			try {
//				this.anfrageEmailService.sendEmail(aKulanzEntity, aEmailNotification);
//			}
//			catch (Exception e) {
//				emailError =BCsLocalizator.getText(createDummyResourceKey("$$Es war nicht möglich informative Email zur Kulanzänderung zu senden. Bitte informieren Sie entsprechenden Personen manuell.##"));
//				this.getLog().error(emailError, e);
//			}
		}
		return emailError;
	}


	/**
	 * This method is called when all requested changes are prepared in EOs. It checks whether the
	 * requested change of Kulanz-state is valid.
	 *
	 * @param aKulanzEntity Kulanz entity to be changed
	 * @param aData modification data
	 * @param aEmailNotification email notification info
	 */
	private void checkStateChangeAndPrepareEmails(
			final BCcKulanzEO aKulanzEntity,
			final BCiAnfrageSaveInfoITO aData,
			BCiAnfrageUpdateOTO aHistoricData,
			final BCiAnfrageEmailNotificationTO aEmailNotification) {

		if (aData.getStatus() == null) {
			return;
		}

		switch (aHistoricData.getOldStatus()) {
		case IN_BEARBEITUNG:
			switch (aData.getStatus()) {
			case IN_BEARBEITUNG:
				break;
			case FERTIG_ZUR_FREIGABE:
				if (!BCnAnfrageTypProgramCode.SONSTIGE.equals(aKulanzEntity.getKulanzAnlass().getKulanzTyp().getProgramCode())
						&& aKulanzEntity.getKulanzBezugLwSet().isEmpty() && aKulanzEntity.getKulanzBezugPramienAntragSet().isEmpty()
						&& aKulanzEntity.getKulanzBezugVfwSet().isEmpty()) {


					throw localizableException(
							BCsLocalizator.getText(createDummyResourceKey("$$Sie müssen mindestens einen Bezug definieren um den Status zu \"Fertig zur Freigabe\" ändern zu können.##"))	,
							null,
							BCnMessageType.WARNING);
				}

				break;
			case GELOESCHT:
				// EMAIL: status changed to Geloescht -> Notification Geloescht
				aEmailNotification.getNotificationTypeList().add(BCnAnfrageEmailNotificationType.GELOESCHT);
				break;
			default:
				throw illegalStateException("Illegal state of Kulanz.", null);
			}
			break;
		case FERTIG_ZUR_FREIGABE:
			switch (aData.getStatus()) {
			case IN_BEARBEITUNG:
			case FERTIG_ZUR_FREIGABE:
				break;
			case FREIGEGEBEN:

				for (BCcKulanzEinzelfreigabeEO freigabe : aKulanzEntity.getKulanzEinzelfreigabeList()) {
					if (!BCnTrueFalseUndefined.TRUE.equals(freigabe.getEinzelfreigabe())) {
						throw localizableException(
								BCsLocalizator.getText(createDummyResourceKey("$$Man kann Status \"Freigegeben\" auswählen nur wenn alle Einzelfreigaben positiv entschieden wurden.##"))	,
								null,
								BCnMessageType.WARNING);
						//You can select status "Released" only if all individual releases have been decided positively.
					}

				}

				aKulanzEntity.setBenutzerAlsFreigegeben(benutzerDAO.getBenutzer(this.getSessionBenutzer().getIdBenutzer()));

				// EMAIL: status changed from FertigZurFreigabe to Freigegeben -> Notification Freigabe
				aEmailNotification.getNotificationTypeList().add(BCnAnfrageEmailNotificationType.FREIGABE);

				break;
			case ABGELEHNT:
				boolean areAllEinzelfreigabeTrue = true;
				for (BCcKulanzEinzelfreigabeEO freigabe : aKulanzEntity.getKulanzEinzelfreigabeList()) {
					// if FALSE or OFFEN
					if (!BCnTrueFalseUndefined.TRUE.equals(freigabe.getEinzelfreigabe())) {
						areAllEinzelfreigabeTrue = false;
						break;
					}
				}

				if (areAllEinzelfreigabeTrue) {
					throw localizableException(
							BCsLocalizator.getText(createDummyResourceKey("$$Sie können den Status zu \"Abgelehnt\" nicht ändern wenn alle Einzelfreigaben positiv entschieden wurden.##"))	,
							null,
							BCnMessageType.WARNING);
					//You cannot change the status to "Rejected" if all individual releases have been positively decided.
				}

				// EMAIL: status changed to Abgelehnt -> Notification Ablehnung
				aEmailNotification.getNotificationTypeList().add(BCnAnfrageEmailNotificationType.ABLEHNUNG);

				break;
			default:
				throw illegalStateException("Illegal state of Kulanz.", null);
			}
			break;
		case FREIGEGEBEN:
			switch (aData.getStatus()) {
			case FERTIG_ZUR_FREIGABE:
				//TODO : implement  after deciding on VFW_AUSNAHMEGENEHMIGUNG_LIST
//				if (this.anfrageCore.isAnfrageUsed(aKulanzEntity)) {
//					throw localizableException(
//							BCsLocalizator.getText(BCrgSDPBundle.KULANZ_EXC_FREITOFERTIGFORUSEDKULANZ),
//							null,
//							BCnMessageType.WARNING);
//				}

				break;
			case FREIGEGEBEN:
				break;
			case UMGESETZT:
				boolean isDifferentUser = false;
				for (BCcKulanzEinzelfreigabeEO freigabe : aKulanzEntity.getKulanzEinzelfreigabeList()) {

					if (freigabe.getBenutzerAlsErfasstVon() != null
							&& (!this.getSessionBenutzer().getIdBenutzer().equals(freigabe.getBenutzerAlsErfasstVon().getIdBenutzer()))) {
						isDifferentUser = true;
					}
				}

				if (!isDifferentUser) {
					throw localizableException(
							BCsLocalizator.getText(createDummyResourceKey("$$Sie dürfen den Status zu \"Freigegeben\" nicht ändern, weil Sie der einzige Benutzer sind, der die Einzelfreigaben erfasst hat.##"))	,
							null,
							BCnMessageType.WARNING);
					//You must not change the status to "Shared" because you are the only user who has captured the individual shares.
				}
				// EMAIL: status changed to Umgesetzt -> Notification Umgesetzt
				aEmailNotification.getNotificationTypeList().add(BCnAnfrageEmailNotificationType.UMGESETZT);

				break;
			default:
				throw illegalStateException("Illegal state of Kulanz.", null);
			}
			break;
		case UMGESETZT:
			switch (aData.getStatus()) {
			case FREIGEGEBEN:
			case UMGESETZT:
				break;
			default:
				throw illegalStateException("Illegal state of Kulanz.", null);
			}
			break;
		case ABGELEHNT:
			switch (aData.getStatus()) {
			case IN_BEARBEITUNG:
			case ABGELEHNT:
				break;
			default:
				throw illegalStateException("Illegal state of Kulanz.", null);
			}
			break;
		case GELOESCHT:
			switch (aData.getStatus()) {
			case IN_BEARBEITUNG:
			case GELOESCHT:
				break;
			default:
				throw illegalStateException("Illegal state of Kulanz.", null);
			}
			break;
		default:
			throw illegalStateException("Unsupported state.", null);
		}
	}


	/**
	 * @param aKulanzEntity Kulanz entity to be updated
	 * @param aData modification data
	 */
	private void processFreigaben(
			final BCcKulanzEO aKulanzEntity,
			final BCiAnfrageSaveInfoITO aData) {

		for (BCiAnfrageFreigabeItemITO freigabeItem : aData.getFreigabeList()) {

			switch (freigabeItem.getObjectState()) {

			case UPDATED: // either changed role or decision

				BCcKulanzEinzelfreigabeEO freigabeEntityToUpdate = this.anfrageCore.findFreigabeEntity(aKulanzEntity, freigabeItem);

				// ***********************************************
				// user changes role of Einzelfreigabe
				if (!freigabeEntityToUpdate.getBenutzerGrp().getIdRolle().equals(freigabeItem.getBenutzerGrp().getId())) {

					// if the updated Freigabe is part of the default Freigaben, then exception
					if (!CollectionUtils.isEmpty(aKulanzEntity.getKulanzAnlass().getKulanzAnlassEinzelfreigabeList())
							&& aKulanzEntity.getKulanzAnlass().getKulanzAnlassEinzelfreigabeList().stream().anyMatch(einzelfreigabe ->
							einzelfreigabe.getIdRolle().compareTo(freigabeEntityToUpdate.getBenutzerGrp().getIdRolle()) == 0)) {

						throw illegalStateException("Default Freigabe cannot be modified.", null);
					}

					if (this.isFieldChangeAllowed4KulanzInBearbeitung(aKulanzEntity.getStatus(),
							aKulanzEntity.getBenutzerGrpAlsZustandig().getBenutzerRolle(),
							aKulanzEntity.getKulanzAnlass() != null
									&& aKulanzEntity.getKulanzAnlass().getKulanzAnlassBearbeitungList()!= null ? aKulanzEntity.getKulanzAnlass().getKulanzAnlassBearbeitungList(): null)) {

						freigabeEntityToUpdate.setBenutzerGrp(this.benutzerDAO.getBenutzerGrp(freigabeItem.getBenutzerGrp().getId()));
					}
					else {
						throw illegalStateException(
								"Only Kulanzen in state 'In Bearbeitung' can be changed by modification of user group at a Kulanz-Einzelfreigabe.",
								null);
					}
				}

				// ***********************************************
				// user changes Einzelfreigabe decision
				if (!freigabeEntityToUpdate.getEinzelfreigabe().equals(freigabeItem.getEinzelfreigabe())) {

					this.anfrageCore.updateEinzelfreigabeValue(aKulanzEntity.getStatus(),
							freigabeEntityToUpdate,
							freigabeItem.getEinzelfreigabe(),
							getSessionBenutzer().getIdBenutzer(),
							freigabeItem.getChangeTimestamp());
				}

				break;
			case INSERTED:

					if (!BCnTrueFalseUndefined.UNDEFINED.equals(freigabeItem.getEinzelfreigabe())) {
						throw illegalStateException("The newly added Einzelfreigabe must have value Undefined (offen).", null);
					}

					BCcKulanzEinzelfreigabeEO ke = new BCcKulanzEinzelfreigabeEO();
					ke.setBenutzerGrp(this.benutzerDAO.getBenutzerGrp(freigabeItem.getBenutzerGrp().getId()));
					ke.setEinzelfreigabe(freigabeItem.getEinzelfreigabe());
					ke.setKulanz(aKulanzEntity);

					aKulanzEntity.getKulanzEinzelfreigabeList().add(ke);

				break;
			case DELETED:
				BCcKulanzEinzelfreigabeEO	freigabeEntityToDelete = this.anfrageCore.findFreigabeEntity(aKulanzEntity, freigabeItem);

					// if the deleted Freigabe is part of the default Freigaben, then exception
					if (!CollectionUtils.isEmpty(aKulanzEntity.getKulanzAnlass().getKulanzAnlassEinzelfreigabeList())
							&& aKulanzEntity.getKulanzAnlass().getKulanzAnlassEinzelfreigabeList().stream().anyMatch(einzelfreigabe ->
							einzelfreigabe.getIdRolle().compareTo(freigabeEntityToDelete.getBenutzerGrp().getIdRolle()) == 0)) {

						// Due to the fact that default Freigabe cannot be deleted in the application, there are only two options how this could happen:
						// hack of the request or user changed Kulanz-Anlass from A to B and back to A with confirmation of reload of default Freigaben
						// (original Freigaben from the first Anlass A are marked as deleted and marked as inserted again with the last Anlass A).
						// This is rare state - that's why we throw general localized exception and the user must try to do the changes again.
						throw localizableException(BCsLocalizator.getText(createDummyResourceKey("$$Changes in Kulanz led to data inconsistency in your browser. Please, close the Kulanz detail, open it and try to do your changes again.##")),
								illegalStateException("Default Freigabe cannot be deleted.", null),
								BCnMessageType.WARNING);
					}

					aKulanzEntity.getKulanzEinzelfreigabeList().remove(freigabeEntityToDelete);

				break;
			default:
				throw illegalStateException("Unsupported item type.", null);
			}
		}


		// check for duplications in the Einzelfreigabe records
		if (!aKulanzEntity.getIstAnfrage()) {
			List<Long> idBenGrp = new ArrayList<>();
			for (BCcKulanzEinzelfreigabeEO kulanzEinzelfreigabeEntity : aKulanzEntity.getKulanzEinzelfreigabeList()) {
				if (!idBenGrp.contains(kulanzEinzelfreigabeEntity.getBenutzerGrp().getIdRolle())) {
					idBenGrp.add(kulanzEinzelfreigabeEntity.getBenutzerGrp().getIdRolle());
				}
				else {

					throw localizableException(BCsLocalizator.getText(createDummyResourceKey("$$The Kulanz has more Einzelfreigabe records for one user group. This is not allowed.##")),
							null,
							BCnMessageType.WARNING);
				}
			}
		}

		if (!aKulanzEntity.getIstAnfrage()) {
			List<BCcRolleEO> kulanzAnlassEinzelfreigabeList = aKulanzEntity.getKulanzAnlass().getKulanzAnlassEinzelfreigabeList();
			List<BCcKulanzEinzelfreigabeEO> kulanzEinzelfreigabeList = aKulanzEntity.getKulanzEinzelfreigabeList();

			if (!CollectionUtils.isEmpty(kulanzAnlassEinzelfreigabeList)) {
				for (BCcRolleEO anlassFreigabeBenutzerGrp : kulanzAnlassEinzelfreigabeList) {
					if (CollectionUtils.isEmpty(kulanzEinzelfreigabeList)
							|| kulanzEinzelfreigabeList.stream().noneMatch(einzelfreigabe -> einzelfreigabe.getBenutzerGrp().getIdRolle().equals(
							anlassFreigabeBenutzerGrp.getIdRolle()))) {
						throw localizableException(BCsLocalizator.getText(createDummyResourceKey("$$Es fehlen Einzelfreigaben welche im Anfrage-Anlass definiert wurden.##")),
								null,
								BCnMessageType.WARNING);

					}
				}
			}
		}

		aKulanzEntity.setOffeneFreigabe(this.anfrageCore.getOffeneFreigabeText(aKulanzEntity));
	}

	private void turnAnfrageToKulanz(final BCcKulanzEO aKulanzEntity) {
		if (!aKulanzEntity.getIstAnfrage()  &&
				(BCnAnfrageStatus.FERTIG_ZUR_FREIGABE.equals(aKulanzEntity.getStatus()))
		) {
			var bemList = anfrageCore.getBemerkungEntityList(aKulanzEntity.getIdKulanz(),getSessionBenutzer().getCurrentBenutzerRole().isHaendlerBenutzerRolle());
			if (!CollectionUtils.isEmpty(bemList)) {
				bemList.forEach(w -> w.setIstGesperrt(true));
			}
		}
	}

	/**
	 * Modify logic that is similar for update and insert operations
	 *
	 * @param aData data from PL
	 * @param aKulanzEntity Kulanz entity to be modified
	 */
	private void defineKulanz(
			final BCiAnfrageSaveInfoITO aData,
			final BCcKulanzEO aKulanzEntity
	  ) {



		if (aData.getIdAnfrage() == null) {
			aKulanzEntity.setNummer(this.anfrageCore.getAnfrageNumber());
		}

		var bgrp = benutzerDAO.getBenutzerRolle(getSessionBenutzer().getCurrentBenutzerRole()) ;

		if (aKulanzEntity != null && aKulanzEntity.getBenutzerGrp() == null) {
			aKulanzEntity.setBenutzerGrp(bgrp);
		}


//		if (this.isFieldChangeAllowed4KulanzInBearbeitung(
//				aKulanzEntity.getStatus(),
//				aKulanzEntity.getBenutzerGrpAlsZustandig().getIdRolle()
//		)) {

			// *******************************
			// Kulanz-Anlass values
			if (aData.getAnlass() == null) {
				throw localizableException(BCsLocalizator.getText(createDummyResourceKey("$$kulanz.exc.notFilledAnlass.text|||You have to define the Kulanz Anlass first.##")), null, BCnMessageType.WARNING);
			}

			// Kulanz Anlass/Bereich has been changed
			if (aKulanzEntity.getKulanzAnlass() != null && aKulanzEntity.getKulanzAnlass().getIdKulanzAnlass().compareTo(aData.getAnlass().getId()) != 0) {
				BCcKulanzAnlassEO kulanzAnlassEntity = this.anfrageAnlassCore.getKulanzAnlassEntity(aData.getAnlass().getId());

				aKulanzEntity.getKulanzEinzelfreigabeList().clear();

				// if PL does not send values for Freigabe, let's load them from the database
				if (CollectionUtils.isEmpty(aData.getFreigabeList())) {
					for (BCcRolleEO freigabeItem : kulanzAnlassEntity.getKulanzAnlassEinzelfreigabeList()) {
						BCcKulanzEinzelfreigabeEO ke = new BCcKulanzEinzelfreigabeEO();
						ke.setBenutzerGrp(freigabeItem);
						ke.setEinzelfreigabe(BCnTrueFalseUndefined.UNDEFINED);
						ke.setKulanz(aKulanzEntity);

						aKulanzEntity.getKulanzEinzelfreigabeList().add(ke);
					}
				}
				else {
					// if PL sends Freigabe items, we don't want to process the deleted Freigaben from PL because the Freigabe list was already
					// cleared in the entity (the Einzelfreigaben for the previous Anlass); that's why we remove the deleted items from the list
					// from PL and this modified list will be processed by the method processFreigaben later on
					List<BCiAnfrageFreigabeItemITO> deletedFreigaben = aData.getFreigabeList().stream().filter(freigabeItem -> BCnListItemState.DELETED.equals(
							freigabeItem.getObjectState())).collect(Collectors.toList());

					if (!CollectionUtils.isEmpty(deletedFreigaben)) {
						aData.getFreigabeList().removeAll(deletedFreigaben);
					}
				}

				// if the Kulanz-Anlass was changed via dialog of "Kulanztyp aendern", the selected Kulanz-Anlass-Loesung might not correspond
				// with the newly selected Anlass (but it can if the Anlass was changed in the Kulanz detail). That's why we delete the Loesung
				// in the request for further process if it does not fit to the new Anlass.
				if (aData.getKulanzAnlassLoesung() != null && aData.getKulanzAnlassLoesung().getId() != null) {
					BCcKulanzAnlassLoesungEO kulanzAnlassLoesungEntity = this.anfrageAnlassCore.getKulanzAnlassLoesungEntity(aData.getKulanzAnlassLoesung().getId());

					if (!kulanzAnlassEntity.getKulanzAnlassLoesungList().contains(kulanzAnlassLoesungEntity)) {
						// remove Loesung from request
						((BCigdAnfrageSaveInfoITO) aData).setKulanzAnlassLoesung(null);
					}
				}



				aKulanzEntity.setKulanzAnlass(kulanzAnlassEntity);
			}

			BCcKulanzAnlassLoesungEO kulanzAnlassLoesungEntity = null;

			if (aData.getKulanzAnlassLoesung() != null && aData.getKulanzAnlassLoesung().getId() != null) {
				kulanzAnlassLoesungEntity = this.anfrageAnlassCore.getKulanzAnlassLoesungEntity(aData.getKulanzAnlassLoesung().getId());

				if (!aKulanzEntity.getKulanzAnlass().getKulanzAnlassLoesungList().contains(kulanzAnlassLoesungEntity)) {
					throw illegalStateException("Selected Loesung is not permitted for the given Anlass.", null);
				}
			}

			aKulanzEntity.setLoesung(aData.getLoesung());
			aKulanzEntity.setKulanzAnlassLoesung(kulanzAnlassLoesungEntity);

		//}







		// *************************************
		// NeuFuerAdmin
		if (BCnAnfrageStatus.UMGESETZT.equals(aKulanzEntity.getStatus()) || BCnAnfrageStatus.ABGELEHNT.equals(aKulanzEntity.getStatus())
				|| BCnAnfrageStatus.GELOESCHT.equals(aKulanzEntity.getStatus())) {
			aKulanzEntity.setIstNeuFuerAdmin(false);
		}
		else {
			aKulanzEntity.setIstNeuFuerAdmin(true);
		}




		// *************************************
		// values from the status dialog
		this.changeStatusDialogValues(aKulanzEntity, aData);
	}


	private void saveNewAnfrageBemerkungen(BCiAnfrageInfoITO aData, BCcKulanzEO aKulanzEntity) {
		List<BCiAnfrageCommentInfoITO> commentList = new ArrayList<>();
		var comment = aData.getComment();
		((BCigdAnfrageCommentInfoITO) comment).setObjectState(BCnListItemState.INSERTED);
		commentList.add(aData.getComment());

		this.processComments(aKulanzEntity, commentList);
	}

	private void processComments(final BCcKulanzEO aKulanzEntity, final List<BCiAnfrageCommentInfoITO> aCommentList) {
		if (aCommentList != null) {
			for (BCiAnfrageCommentInfoITO commentIterator : aCommentList) {
				BCigdAnfrageCommentInfoITO comment = (BCigdAnfrageCommentInfoITO) commentIterator;

				comment.setIdParent(aKulanzEntity.getIdKulanz());

				if (getSessionBenutzer().getCurrentBenutzerRole().isHaendlerBenutzerRolle()) {
					comment.setWerKannSehen(BCnAdminInternAllClassification.ALL);
				}

				if (BCnListItemState.INSERTED.equals(comment.getObjectState())) {
					this.insertComment(comment);
				}
				else if (BCnListItemState.UPDATED.equals(comment.getObjectState())) {
						this.updateComment(comment);
				}
				else if (BCnListItemState.DELETED.equals(comment.getObjectState())) {
						this.deleteComment(comment.getIdBemerkung(), comment.getChangeTimestamp());
				}
			}
		}
	}



	private Long insertComment(final BCiAnfrageCommentInfoITO aComment, boolean aDuplicateDocument) {
		if (aComment.getIdParent() == null) {
			throw illegalStateException("You have to save the Kulanz first to insert comment via this function.", null);
		}

		BCcKulanzEO kulanzEntity = this.anfrageCore.getAnfrageEntity(aComment.getIdParent());
		//	this.checkAccessToDetail(kulanzEntity, false);

		BCcKulanzBemerkungEO bemerkungEntity = new BCcKulanzBemerkungEO();
		BCcDokumentEO documentEO = null;
		if (aComment.getDocument() != null && aComment.getDocument().getId() != null) {
			var docId = aComment.getDocument().getId();

			if (aDuplicateDocument) {
				var tDoc = documentCore.getDocument(docId);

				if (tDoc.getIstTemporal()) {
					documentEO = this.documentCore.confirmTemporalDocumentOfActualUser(docId, true);
				}
				else {

					BCcgdDocumentITO ito = new BCcgdDocumentITO();
					ito.setDocumentData(tDoc.getDokDatei());
					ito.setDocumentName(tDoc.getDokName());
					ito.setDocumentExtension(tDoc.getErweiterung());
					ito.setTemporary(false);
					ito.setCreateDate(tDoc.getCreateDate());

					var newDocId = documentCore.insertDocument(ito);
					documentEO = documentCore.getDocument(newDocId);
				}
			}
			else {
				documentEO = documentCore.confirmTemporalDocumentOfActualUser(docId, true);
			}
		}

		bemerkungEntity.setBemerkung(aComment.getBemerkung());
		bemerkungEntity.setDatum(Calendar.getInstance().getTime());
		bemerkungEntity.setKulanz(kulanzEntity);
		bemerkungEntity.setDokument(documentEO);
		bemerkungEntity.setIstGesperrt(false);
		bemerkungEntity.setWerKannSehen(aComment.getWerKannSehen());
		bemerkungEntity.setBenutzerGrp(benutzerDAO.getBenutzerGrp(getSessionBenutzer().getCurrentBenutzerRole()));

		List<BCcKulanzBemerkungFuerEO> kulanzBemerkungFuer = new ArrayList<>();
		bemerkungEntity.setKulanzBemerkungFuer(kulanzBemerkungFuer);

//		boolean isEmpfaengerListeEnabled = this.rechtCore.isFunctionAllowed(
//				BCsStringUtils.join(
//						BCcgRechtMetadata.COMMON.MODULE_NAME,
//						BCcgRechtMetadata.COMMON.DEFINE_COMMENT_RECIPIENT));
//		if (isEmpfaengerListeEnabled) {
		if (aComment.getRecipientType() == null
				|| (BCnCommentRecipientType.BEMERKUNG_FUER_EMPFAENGER.equals(aComment.getRecipientType())
				&& CollectionUtils.isEmpty(aComment.getEmpfaengerList()))
				|| (BCnCommentRecipientType.BEMERKUNG_NUR_FUER_MICH.equals(aComment.getRecipientType())
				&& !CollectionUtils.isEmpty(aComment.getEmpfaengerList()))) {

			throw illegalStateException("Unsupported state of comment.", null);
		}
			if (!CollectionUtils.isEmpty(aComment.getEmpfaengerList())) {
				for(BCiCommonEmpfaengerItemITO bemerkungFuer : aComment.getEmpfaengerList()) {
					if (bemerkungFuer.getId() == null) {
						continue;
					}

					BCcKulanzBemerkungFuerEO bemerkungFuerEntity = this.initializeBemerkungFuerEntity(
							bemerkungEntity,benutzerDAO.getBenutzerGrp(bemerkungFuer.getId()));
					kulanzBemerkungFuer.add(bemerkungFuerEntity);
				}
			}
		//}


		Long commentId = anfrageCore.insertComment(bemerkungEntity);
		checkEmpfaengerListe(bemerkungEntity);

		return commentId;
	}

	private BCcKulanzBemerkungFuerEO initializeBemerkungFuerEntity(
			final BCcKulanzBemerkungEO aBemerkungEntity,
			final BCcRolleEO aBenutzerGrp) {

		BCcKulanzBemerkungFuerEO bemerkungFuerEntity = new BCcKulanzBemerkungFuerEO();

		// if the user creates a comment for his own user role, set istGelesen to true
		bemerkungFuerEntity.setIstGelesen(getSessionBenutzer().getCurrentBenutzerRole().equals(aBenutzerGrp.getBenutzerRolle()));
		bemerkungFuerEntity.setBenutzerGrp(aBenutzerGrp);
		bemerkungFuerEntity.setKulanzBemerkung(aBemerkungEntity);

		return bemerkungFuerEntity;
	}

	private void checkEmpfaengerListe(final BCcKulanzBemerkungEO aKulanzBemerkung) {

		List<BCiCommonLongAndStringOTO> commentUserGroups = this.getCommentUserGroups(
				aKulanzBemerkung.getWerKannSehen(),
				aKulanzBemerkung.getKulanz().getKulanzAnlass().getIdKulanzAnlass());
		List<Long> commentUserGroupIds = new ArrayList<>(commentUserGroups.size());
		for (BCiCommonLongAndStringOTO empfaengerItemOTO : commentUserGroups) {
			commentUserGroupIds.add(empfaengerItemOTO.getId());
		}

		for (BCcKulanzBemerkungFuerEO kulanzBemerkungFuer : aKulanzBemerkung.getKulanzBemerkungFuer()) {
			if (!commentUserGroupIds.contains(kulanzBemerkungFuer.getBenutzerGrp().getIdRolle())) {
				throw illegalStateException(
						"Empfaenger-Liste contains some user groups that do not correspond with the allowed user roles for the given SichtbarFuer.",
						null);
			}
		}

	}

	private void defineAnfrage(
			final BCiAnfrageInfoITO aData,
			final BCcKulanzEO aKulanzEntity
	) {

		if(aData.getIdAnfrage() == null)
			aKulanzEntity.setNummer(this.anfrageCore.getAnfrageNumber());

		var bgrp =getSessionBenutzer().getCurrentBenutzerRole();

		if (aKulanzEntity != null && aKulanzEntity.getBenutzerGrp() == null) {
			aKulanzEntity.setBenutzerGrp(this.benutzerDAO.getBenutzerRolle(bgrp));
		}

		// *************************************
		// NeuFuerAdmin
		if (BCnAnfrageStatus.UMGESETZT.equals(aKulanzEntity.getStatus()) || BCnAnfrageStatus.ABGELEHNT.equals(aKulanzEntity.getStatus())
				|| BCnAnfrageStatus.GELOESCHT.equals(aKulanzEntity.getStatus())) {
			aKulanzEntity.setIstNeuFuerAdmin(false);
		}
			else {
			aKulanzEntity.setIstNeuFuerAdmin(true);
		}

		// *************************************
		// values from the status dialog
		this.changeStatusDialogValues(aKulanzEntity, aData);
	}


	/**
	 * @param aKulanzEntity Kulanz entity to be modified
	 * @param aData modification data from PL
	 */
	private void switchZustaendig(
			final BCcKulanzEO aKulanzEntity,
			final BCiAbstractKulanzInfoITO aData) {

		if (getSessionBenutzer().getCurrentBenutzerRole().isHaendlerBenutzerRolle()) {
			throw localizableException(BCsLocalizator.getText(BCrBCBundle.COMMON_EXC_NOPERMISSION_TEXT), null, BCnMessageType.WARNING);
		}

		if (aData.getZustaendig() != null && aData.getZustaendig().getId() != null && aData.getZustaendig().getId() > 0) {
			Optional<BCcRolleEO> zustaendig = this.benutzerDAO.getBenutzerRolleDefinition().stream().filter(x -> x.getIdRolle().equals(aData.getZustaendig().getId())).findFirst();
			aKulanzEntity.setBenutzerGrpAlsZustandig(zustaendig.orElse(null));
		}

	}


	private void postprocessZustaendig(final BCcKulanzEO aKulanzEntity) {
		// requested Zustaendig value for the listed Kulanz statuses
		if (BCnAnfrageStatus.FREIGEGEBEN.equals(aKulanzEntity.getStatus())) {
			BCcRolleEO defaultUserRole = this.getUserRoleAsZustaendigForFreigegeben(aKulanzEntity.getKulanzAnlass());
			aKulanzEntity.setBenutzerGrpAlsZustandig(defaultUserRole);
		}
		else if (BCnAnfrageStatus.UMGESETZT.equals(aKulanzEntity.getStatus())) {
			aKulanzEntity.setBenutzerGrpAlsZustandig(null);
		}
		else if (BCnAnfrageStatus.ABGELEHNT.equals(aKulanzEntity.getStatus()) || BCnAnfrageStatus.GELOESCHT.equals(aKulanzEntity.getStatus())) {
			aKulanzEntity.setBenutzerGrpAlsZustandig(null);
		}
		else if (BCnAnfrageStatus.FERTIG_ZUR_FREIGABE.equals(aKulanzEntity.getStatus())) {
			aKulanzEntity.setBenutzerGrpAlsZustandig(null);
		}

		if ((BCnAnfrageStatus.IN_BEARBEITUNG.equals(aKulanzEntity.getStatus()) || BCnAnfrageStatus.FREIGEGEBEN.equals(aKulanzEntity.getStatus()))
				&& aKulanzEntity.getBenutzerGrpAlsZustandig() == null) {

			throw localizableException(BCsLocalizator.getText(createDummyResourceKey("$$anfrage.exc.zustaendigNotDefined.text|||Sie müssen das Feld Zuständig erfassen.\"##")), null, BCnMessageType.WARNING);
		}
	}

	/**
	 * Change values in Kulanz entity that are editable in the Kulanz status dialog
	 *
	 * @param aKulanzEntity Kulanz entity to be updated
	 * @param aData data from PL
	 */
	private void changeStatusDialogValues(
			final BCcKulanzEO aKulanzEntity,
			final BCiAbstractKulanzInfoITO aData
	) {

		switchZustaendig(aKulanzEntity, aData);

		if (aData.getBearbeiter() != null && aData.getBearbeiter().getId() != null
		) {

			aKulanzEntity.setBenutzerAlsVkfBearbeiter(benutzerDAO.getBenutzer(aData.getBearbeiter().getId()));
		}

		if (aData.getStatus() != null) {
			if (this.getStatusList4Status(aKulanzEntity).contains(aData.getStatus())) {
				aKulanzEntity.setStatus(aData.getStatus());
			}
			else {
				throw illegalStateException("Unsupported state!", null);
			}
		}

		postprocessZustaendig(aKulanzEntity);
	}

	private void createDeafultEinzelfreigabe(BCcKulanzEO aKulanzEntity) {

		var list = aKulanzEntity.getKulanzAnlass().getKulanzAnlassEinzelfreigabeList();
		if (CollectionUtils.isEmpty(list))
			return;

		for (var l : list) {

			BCcKulanzEinzelfreigabeEO ke = new BCcKulanzEinzelfreigabeEO();
			ke.setBenutzerGrp(this.benutzerDAO.getBenutzerRolle(l.getBenutzerRolle()));
			ke.setEinzelfreigabe(BCnTrueFalseUndefined.UNDEFINED);
			ke.setKulanz(aKulanzEntity);

			aKulanzEntity.getKulanzEinzelfreigabeList().add(ke);
		}
	}


	private List<BCnAnfrageStatus> getStatusList4Status(final BCcKulanzEO aKulanzEntity) {
		List<BCnAnfrageStatus> result = new ArrayList<>();

		switch (aKulanzEntity.getStatus()) {
		case IN_BEARBEITUNG:
			result.add(BCnAnfrageStatus.IN_BEARBEITUNG);
			if(aKulanzEntity.getIstAnfrage()){
				result.add(BCnAnfrageStatus.UMGESETZT);
			}
			else {
				result.add(BCnAnfrageStatus.FERTIG_ZUR_FREIGABE);
			}
			result.add(BCnAnfrageStatus.GELOESCHT);
			break;
		case FERTIG_ZUR_FREIGABE:
			result.add(BCnAnfrageStatus.IN_BEARBEITUNG);
			result.add(BCnAnfrageStatus.FERTIG_ZUR_FREIGABE);
			result.add(BCnAnfrageStatus.FREIGEGEBEN);
			result.add(BCnAnfrageStatus.ABGELEHNT);
			break;
		case FREIGEGEBEN:
			result.add(BCnAnfrageStatus.FERTIG_ZUR_FREIGABE);
			result.add(BCnAnfrageStatus.UMGESETZT);

			break;
		case UMGESETZT:
			result.add(BCnAnfrageStatus.FREIGEGEBEN);
			result.add(BCnAnfrageStatus.UMGESETZT);
			break;
		case ABGELEHNT:
			result.add(BCnAnfrageStatus.IN_BEARBEITUNG);
			result.add(BCnAnfrageStatus.ABGELEHNT);
			break;
		case GELOESCHT:
			result.add(BCnAnfrageStatus.IN_BEARBEITUNG);
			result.add(BCnAnfrageStatus.GELOESCHT);
			break;
		default:
			throw illegalStateException("Unsupported state.", null);
		}

		return result;
	}

//	private boolean checkAllFreigabeIsJa(long aIdAnfrage){
//
//		return anfrageCore.isFreigabeAvailableFor(aIdAnfrage, Collections.singletonList(BCnTrueFalseUndefined.TRUE),true);
//	}
//
//	private boolean checkAllFreigabeIsOpen(long aIdAnfrage){
//
//		return anfrageCore.isFreigabeAvailableFor(aIdAnfrage, Collections.singletonList(BCnTrueFalseUndefined.UNDEFINED),true);
//	}
//
//	private boolean checkAlteastOneFreigabeIsNeinOpen(long aIdAnfrage){
//		return anfrageCore.isFreigabeAvailableFor(aIdAnfrage, Arrays.asList(BCnTrueFalseUndefined.UNDEFINED,BCnTrueFalseUndefined.FALSE),false);
//	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.MODIFY_ANFRAGE)
	public void deleteComment(Long aIdKulanzBemerkung, Long aVersion) {
		BCcKulanzBemerkungEO comment = this.anfrageCore.getKulanzBemerkung(aIdKulanzBemerkung);
		this.checkDeleteUpdateCommentAllowed(
				aIdKulanzBemerkung,
				comment.getKulanz().getIdKulanz(),
				comment.getCreateUserId(),
				comment.getDatum());
		comment.setChangeTimestamp(aVersion);
		this.anfrageCore.deleteKulanzBemerkung(comment);
	}

    @Override
    @Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.VIEW_ANFRAGE_LIST)
    public BCiAnfrageStatusInfoOTO getStatusInitValues(BCiNewAnfrageStatusInfoITO aRequest) {
        BCcKulanzEO kulanzEntity = this.resolveKulanzEntity4Request(aRequest);
        this.checkAccessToDetail(kulanzEntity);
        Long idAnfrage = aRequest.getIdAnfrage();


        List<BCiAnfrageFreigabeItemTO<?>> freigabeList = BCsObjectUtils.castObject(aRequest.getFreigabeList());
        if (CollectionUtils.isEmpty(freigabeList)) {
            freigabeList = BCsObjectUtils.castObject(this.anfrageCore.getFreigabeList(
                    kulanzEntity,
                    false,
                    kulanzEntity.getKulanzAnlass(),
                    getSessionBenutzer()));
        }


        Boolean displayFreigabeQuestionOnConfirmation = false;

        // user manually changed status in the status dialog
        if (aRequest.getStatus() != null) {

            // calculate whether to show Freigabe switching dialog on saving or not
            if (BCnAnfrageStatus.IN_BEARBEITUNG.equals(kulanzEntity.getStatus())
                    && BCnAnfrageStatus.FERTIG_ZUR_FREIGABE.equals(aRequest.getStatus())) {

                if (!CollectionUtils.isEmpty(freigabeList)
                        && freigabeList.stream()
                        .anyMatch(item -> item.getBenutzerGrp() != null
                                && item.getBenutzerGrp().getId() != null
                                && item.getBenutzerGrp().getText().equals(this.getSessionBenutzer().getCurrentBenutzerRole().getText()))) {

                    displayFreigabeQuestionOnConfirmation = true;
                }
            }

            List<BCiCommonLongAndStringOTO> zustaendigList4StatusChangeDialog = this.getZustaendigList4StatusChangeDialog(aRequest);
            boolean isZustaendigEmpty = CollectionUtils.isEmpty(zustaendigList4StatusChangeDialog);

            // if no Zustaendig can be selected to the given Status...
            if (isZustaendigEmpty) {
                var result = initializeKulanzStatusInfoOto(
                        aRequest.getStatus(),
                        (BCiCommonLongAndStringOTO) null,
                        this.rechtCore.resolvePermissionLevel(BCnPermissionLevel.DISABLED),
                        displayFreigabeQuestionOnConfirmation);
                assignStatusInitRechte(result);
                return result;
            } else if (zustaendigList4StatusChangeDialog.size() == 1) {
                BCcRolleEO benutzerGrp = this.benutzerDAO.getBenutzerGrp(zustaendigList4StatusChangeDialog.get(0).getId());
                var result = initializeKulanzStatusInfoOto(
                        aRequest.getStatus(),
                        benutzerGrp,
                        this.rechtCore.resolvePermissionLevel(BCnPermissionLevel.ENABLED),
                        displayFreigabeQuestionOnConfirmation);
                assignStatusInitRechte(result);
                return result;
            } else if ((idAnfrage == null || idAnfrage < 0)
                    && BCnAnfrageStatus.IN_BEARBEITUNG.equals(aRequest.getStatus())) {

                // new Kulanz has Zustaendigkeit = GLV per default
							BCcRolleEO currentUserBenutzerGrp = getNewAnfrageDefaultZustaendigUserRole(kulanzEntity);
                var result = initializeKulanzStatusInfoOto(
                        aRequest.getStatus(),
										    currentUserBenutzerGrp,
                        this.rechtCore.resolvePermissionLevel(BCnPermissionLevel.ENABLED),
                        displayFreigabeQuestionOnConfirmation);
                assignStatusInitRechte(result);
                return result;
            } else {
                // NOT VALID ANYMORE - try to initialize Zustaendig according to the current state of Kulanz or offer the current user role as default
                // var initialBenutzerGrp = this.benutzerGrpCore.getBenutzerGrp(this.currentUser.getIdBenutzerGrp();

                // VALID - initial user should be from KulanzAnlass
                var initialBenutzerGrp = kulanzEntity.getKulanzAnlass().getBenutzerGrpAlsZustDefault();
                BCcRolleEO zustaendig = ObjectUtils.defaultIfNull(
                        kulanzEntity.getBenutzerGrpAlsZustandig(),
                        initialBenutzerGrp);

                var result = initializeKulanzStatusInfoOto(
                        aRequest.getStatus(),
                        zustaendig,
                        this.rechtCore.resolvePermissionLevel(BCnPermissionLevel.ENABLED),
                        displayFreigabeQuestionOnConfirmation);
                assignStatusInitRechte(result);
                return result;
            }
        }
        // the special logic is only for the possible automatical switch to "Freigegeben"
        if (!BCnAnfrageStatus.FERTIG_ZUR_FREIGABE.equals(kulanzEntity.getStatus())) {
            if (idAnfrage == null || idAnfrage < 0) {
                // new Kulanz has no status and Zustaendigkeit = GLV per default
                BCcRolleEO currentUserBenutzerGrp = getNewAnfrageDefaultZustaendigUserRole(kulanzEntity);

                var result = initializeKulanzStatusInfoOto(
										BCnAnfrageStatus.IN_BEARBEITUNG,
										currentUserBenutzerGrp,
                        this.rechtCore.resolvePermissionLevel(BCnPermissionLevel.ENABLED),
                        false);
                assignStatusInitRechte(result);
                return result;
            } else {
                var result = initializeKulanzStatusInfoOto(
                        kulanzEntity.getStatus(),
                        kulanzEntity.getBenutzerGrpAlsZustandig(),
                        kulanzEntity.getBenutzerGrpAlsZustandig() != null
                                ? this.rechtCore.resolvePermissionLevel(BCnPermissionLevel.ENABLED)
                                : this.rechtCore.resolvePermissionLevel(BCnPermissionLevel.DISABLED),
                        false);
                assignStatusInitRechte(result);
                return result;
            }
        }
        boolean isConfirmed = true;
        for (BCiAnfrageFreigabeItemTO<?> freigabeItem : freigabeList) {
            if (!BCnTrueFalseUndefined.TRUE.equals(freigabeItem.getEinzelfreigabe())) {
                isConfirmed = false;
                break;
            }
        }

        // only if all Freigaben are confirmed we should offer the new status and Zustaendigkeit
        if (isConfirmed) {
            BCcRolleEO userRole = this.getUserRoleAsZustaendigForFreigegeben(kulanzEntity.getKulanzAnlass());
            var result = initializeKulanzStatusInfoOto(
                    BCnAnfrageStatus.FREIGEGEBEN,
                    userRole,
                    this.rechtCore.resolvePermissionLevel(BCnPermissionLevel.ENABLED),
                    false);
            assignStatusInitRechte(result);
            return result;
        }
        var result = initializeKulanzStatusInfoOto(
                kulanzEntity.getStatus(),
                kulanzEntity.getBenutzerGrpAlsZustandig(),
                kulanzEntity.getBenutzerGrpAlsZustandig() != null
                        ? this.rechtCore.resolvePermissionLevel(BCnPermissionLevel.ENABLED)
                        : this.rechtCore.resolvePermissionLevel(BCnPermissionLevel.DISABLED),
                false);
        assignStatusInitRechte(result);
        return result;
    }


	private BCcRolleEO getNewAnfrageDefaultZustaendigUserRole(BCcKulanzEO aKulanzEntity) {
		// new Kulanz has status In Bearbeitung and Zustaendigkeit = current user per default
		BCcRolleEO currentUserBenutzerGrp = this.benutzerDAO.getBenutzerGrp(getSessionBenutzer().getCurrentBenutzerRole());
		var accessRoles = getAccessRoles(aKulanzEntity);
		return (accessRoles.stream().anyMatch(w -> w.getIdRolle().equals(currentUserBenutzerGrp.getIdRolle()))
			? currentUserBenutzerGrp
			: null);
	}

	private List<BCcRolleEO> getAccessRoles(BCcKulanzEO aKulanzEntity) {
		var accessRoles = aKulanzEntity.getKulanzAnlass().getKulanzAnlassBearbeitungList();
		return accessRoles;
	}

    @Override
    @Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.MODIFY_ANFRAGE)
    public void updateComment(BCiAnfrageCommentInfoITO aComment) {
        // if dealer can see this comment, WerKannSehen must be ALL - but dealer does not send this information from PL
        if (this.getSessionBenutzer().getCurrentBenutzerRole().isHaendlerBenutzerRolle()) {
            ((BCigdCommonCommentInfoITO) aComment).setWerKannSehen(BCnAdminInternAllClassification.ALL);
        }

        BCcKulanzBemerkungEO kulanzBemerkung = this.anfrageCore.getKulanzBemerkung(aComment.getIdBemerkung());
        kulanzBemerkung.setChangeTimestamp(aComment.getChangeTimestamp());
        this.checkAccessToDetail(kulanzBemerkung.getKulanz());

        // without this "if" statement the logic could return incorrect warnings that e.g. the comment
        // cannot be updated (although the user wanted to change the Gelesen field only)
        if (!Objects.equals(kulanzBemerkung.getChangeTimestamp(), aComment.getChangeTimestamp())) {
            throw localizableException(
                    BCsLocalizator.getText(BCrBCBundle.COMMON_EXC_OPTIMISTICLOCKINGFAILURE_TEXT),
                    null,
                    BCnMessageType.WARNING);
        }

        // **************************************
        // update of the common fields
        Long idDokumentEO = null;
        Long idDokumentITO = null;
        if (kulanzBemerkung.getDokument() != null) {
            idDokumentEO = kulanzBemerkung.getDokument().getIdDokument();
        }
        if (aComment.getDocument() != null) {
            idDokumentITO = aComment.getDocument().getId();
        }

        if (!Objects.equals(aComment.getBemerkung(), kulanzBemerkung.getBemerkung())
                || !Objects.equals(aComment.getWerKannSehen(), kulanzBemerkung.getWerKannSehen())
                || !Objects.equals(idDokumentITO, idDokumentEO)) {

            this.anfrageCore.checkDeleteUpdateCommentAllowed(
                    kulanzBemerkung.getIdKulanzBemerkung(),
                    kulanzBemerkung.getKulanz().getIdKulanz(),
                    kulanzBemerkung.getKulanz().getCreateUserId(),
                    kulanzBemerkung.getDatum(),
                    aIdParent -> anfrageCore.getLatestIdKulanzBemerkung(aIdParent), getSessionBenutzer());

            kulanzBemerkung.setBemerkung(aComment.getBemerkung());
            kulanzBemerkung.setWerKannSehen(aComment.getWerKannSehen());
            // change the Gelesen to false after each change of the comment for all user groups except of
            // the actual one
            for (BCcKulanzBemerkungFuerEO bemerkungFuer : kulanzBemerkung.getKulanzBemerkungFuer()) {
                if (!this.getSessionBenutzer().getIdBenutzer().equals(bemerkungFuer.getBenutzerGrp().getIdRolle())) {
                    bemerkungFuer.setIstGelesen(false);
                }
            }
        }

        // **************************************
        // Empfaenger-Liste modification
//		if (this.rechtCore.isFunctionAllowed(
//				BCsStringUtils.join(
//						BCcgRechtMetadata.COMMON.MODULE_NAME,
//						BCcgRechtMetadata.COMMON.DEFINE_COMMENT_RECIPIENT))) {

        if (aComment.getRecipientType() == null
                || (BCnCommentRecipientType.BEMERKUNG_FUER_EMPFAENGER.equals(aComment.getRecipientType())
                && CollectionUtils.isEmpty(aComment.getEmpfaengerList()))
                || (BCnCommentRecipientType.BEMERKUNG_NUR_FUER_MICH.equals(aComment.getRecipientType())
                && !CollectionUtils.isEmpty(aComment.getEmpfaengerList()))) {

            throw illegalStateException("Unsupported state of comment.", null);
        }

        // get IDs of the user groups on PL
        Set<Long> benutzerGrpIds = new HashSet<>();
        if (!CollectionUtils.isEmpty(aComment.getEmpfaengerList())) {
            for (BCiCommonEmpfaengerItemITO benutzerGrpItem : aComment.getEmpfaengerList()) {
                benutzerGrpIds.add(benutzerGrpItem.getId());
            }
        }

        boolean isEmpfaengerListChanged = false;

        // remove delete user groups
        Iterator<BCcKulanzBemerkungFuerEO> iterator = kulanzBemerkung.getKulanzBemerkungFuer().iterator();
        while (iterator.hasNext()) {
            BCcKulanzBemerkungFuerEO bemerkungFuerEntity = iterator.next();

            if (!benutzerGrpIds.contains(bemerkungFuerEntity.getBenutzerGrp().getIdRolle())) {
                if (bemerkungFuerEntity.getIstGelesen()) {
                    throw localizableException(
                            BCsLocalizator.getText(createDummyResourceKey("$$common.exc.geleseneBemerkungFuerCannotBeDeleted.text|||You are not allowed to remove the Empfänger-Liste item when the corresponding user group has read the comment.##")),
                            null,
                            BCnMessageType.WARNING);
                }

                iterator.remove();
                isEmpfaengerListChanged = true;
            } else {
                benutzerGrpIds.remove(bemerkungFuerEntity.getBenutzerGrp().getIdRolle());
            }
        }

        // add new user groups
        for (Long idBenutzerGrp : benutzerGrpIds) {
            isEmpfaengerListChanged = true;

            BCcKulanzBemerkungFuerEO kulanzBemerkungFuerEntity = this.initializeBemerkungFuerEntity(
                    kulanzBemerkung,
                    benutzerDAO.getBenutzerGrp(idBenutzerGrp));
            kulanzBemerkung.getKulanzBemerkungFuer().add(kulanzBemerkungFuerEntity);
        }

        // do the consistence checks
        if (isEmpfaengerListChanged) {
            if (!this.getSessionBenutzer().getIdBenutzer().equals(kulanzBemerkung.getCreateUserId())) {
                throw localizableException(
                        BCsLocalizator.getText(createDummyResourceKey("$$You are not allowed to modify the Empfänger-Liste when you haven't created this comment.##")),
                        null,
                        BCnMessageType.WARNING);
            }

            checkEmpfaengerListe(kulanzBemerkung);
        }


        // add the default user group if the comment is not assigned to any user group
        if (CollectionUtils.isEmpty(kulanzBemerkung.getKulanzBemerkungFuer())) {
            BCcKulanzBemerkungFuerEO kulanzBemerkungFuerEntity = this.initializeBemerkungFuerEntity(
                    kulanzBemerkung,
                    this.benutzerDAO.getBenutzerGrp(BCnBenutzerRolle.INTERNAL_DEPARTMENTS_ADMIN));
            kulanzBemerkung.getKulanzBemerkungFuer().add(kulanzBemerkungFuerEntity);
        }


        // **************************************
        // update of the Gelesen field
        if (aComment.getIstGelesen() != null) {
            for (BCcKulanzBemerkungFuerEO bemerkungFuer : kulanzBemerkung.getKulanzBemerkungFuer()) {
                if (bemerkungFuer.getBenutzerGrp().getIdRolle().compareTo(this.getSessionBenutzer().getIdBenutzer()) == 0) {
                    bemerkungFuer.setIstGelesen(aComment.getIstGelesen());
                    break;
                }
            }
        }
        this.anfrageCore.updateKulanzBemerkung(kulanzBemerkung);
    }

		@Override
		@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.MODIFY_ANFRAGE)
		public String updateAnfrage(final BCiAnfrageSaveInfoITO aData) {
			var result = this.updateKulanz(aData);
			return result.getError();
		}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.MODIFY_ANFRAGE)
	public List<BCiAnfrageFreigabeItemOTO> getDefaultFreigabeList(final BCiAnfrageBasicInfoRequestITO aRequest) {

		BCcKulanzEO kulanzEntity = this.resolveKulanzEntity4Request(aRequest);
		BCcKulanzAnlassEO kulanzAnlassEntity = this.anfrageAnlassCore.getKulanzAnlassEntity(aRequest.getAnlass().getId());

		return this.anfrageCore.getFreigabeList(kulanzEntity, true, kulanzAnlassEntity,getSessionBenutzer());
	}

	private void assignStatusInitRechte(BCiAnfrageStatusInfoOTO aResult) {
        ((BCigdAnfrageStatusInfoOTO) aResult).setStatusChangePermission(this.rechtCore.resolvePermissionLevel(BCnPermissionLevel.ENABLED));
        ((BCigdAnfrageStatusInfoOTO) aResult).setBearbeiterVisibilityPermission(this.rechtCore.resolvePermissionLevel(BCnPermissionLevel.ENABLED));
    }

    private BCcRolleEO getUserRoleAsZustaendigForFreigegeben(final BCcKulanzAnlassEO aKulanzAnlass) {
        return aKulanzAnlass.getBenutzerGrpAlsZustFreig();
    }

    private void checkDeleteUpdateCommentAllowed(final Long aIdBemerkung,
												 final Long aIdParent,
												 final Long aIdCreateUser,
												 final Date aDatum) {
		if (aIdCreateUser.compareTo(this.getSessionBenutzer().getIdBenutzer()) != 0) {
			throw localizableException(
					BCsLocalizator.getText(BCsResourceManagementUtils.createDummyResourceKey("The comment can be deleted/created just by the create user")),
					null,
					BCnMessageType.WARNING);
		}

		Date now = new Date();
		long difference = (now.getTime() - aDatum.getTime()) / DateUtils.MILLIS_PER_HOUR;
		if (difference > BCsDateUtils.HOURS_PER_DAY) {
			throw localizableException(
					BCsLocalizator.getText(BCsResourceManagementUtils.createDummyResourceKey("The comment can be deleted/updated within 24 hours after the creation")),
					null,
					BCnMessageType.WARNING);
		}

		Long maxIdBemerkung = anfrageCore.getLatestIdKulanzBemerkung(aIdParent);

		if (maxIdBemerkung.compareTo(aIdBemerkung) > 0) {
			throw localizableException(
					BCsLocalizator.getText(BCsResourceManagementUtils.createDummyResourceKey("The comment cannot be deleted/updated if there is some newer one created")),
					null,
					BCnMessageType.WARNING);
		}
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.MODIFY_ANFRAGE)
	public List<BCiCommonEmpfaengerItemOTO> restrictCommentUserGroups(final BCiCommentRestrictEmpfaengerRequestITO aRequest) {
		return this.anfrageCore.restrictEmpfaengerList(aRequest.getEmpfaengerList(),
				this.getUserRoleArray4EmpfaengerListe(aRequest.getClassification(), aRequest.getIdAnfrageAnlass()));
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.MODIFY_ANFRAGE)
	public BCiDocumentOTO getSampleDocument4Import(BCiAnfrageBasicInfoRequestITO aRequest) {
		BCcKulanzEO kulanzEO = this.resolveKulanzEntity4Request(aRequest);
		return this.anfrageCore.getSampleDocument4Import(kulanzEO);

	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.MODIFY_ANFRAGE)
	public BCiAnfrageBezugImportInfoOTO importBezuege(final BCiAnfrageBezugImportRequestITO aRequest) {

    BCcKulanzEO kulanzEO = this.resolveKulanzEntity4Request(aRequest);
		BCcDokumentEO dokumentEO = this.documentCore.getDocument(aRequest.getIdDocument());

		var bytes =dokumentEO.getDokDatei();
		dokumentEO.setDokDatei(bytes);

		if (!BCnAnfrageTypProgramCode.PRAEMIENANTRAG.equals(kulanzEO.getKulanzAnlass().getKulanzTyp().getProgramCode())) {

			throw illegalStateException("This Kulanztyp does not support importing of Bezuege. (Kulanz-identifier=" + aRequest + ")", null);
		}

		return anfrageCore.importBezuege(dokumentEO, kulanzEO);
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.MODIFY_ANFRAGE)
	public BCiAnfrageBezugInfoOTO getBezugInfo(BCiAnfrageBezugInfoRequestITO aRequest) {

		BCcKulanzEO kulanzEntity = this.resolveKulanzEntity4Request(aRequest);

		BCigdAnfrageBezugInfoOTO result = new BCcgdAnfrageBezugInfoOTO();
		result.setBezugList(this.anfrageCore.getBezugList(aRequest.getIdAnfrage(), kulanzEntity));

		if (this.isFieldChangeAllowed4KulanzInBearbeitung(
				kulanzEntity.getStatus(),
				kulanzEntity.getBenutzerGrpAlsZustandig() != null ? kulanzEntity.getBenutzerGrpAlsZustandig().getBenutzerRolle() : null,
				kulanzEntity.getKulanzAnlass() != null && kulanzEntity.getKulanzAnlass().getKulanzAnlassBearbeitungList() != null
						? kulanzEntity.getKulanzAnlass().getKulanzAnlassBearbeitungList()
						: null)) {

			BCnAnfrageTypProgramCode anfrageTypProgramCode = kulanzEntity.getKulanzAnlass().getKulanzTyp().getProgramCode();
			result.setImportPermission(BCnAnfrageTypProgramCode.PRAEMIENANTRAG.equals(anfrageTypProgramCode)
					? BCnPermissionLevel.ENABLED
					: BCnPermissionLevel.HIDDEN);
			result.setModifyPermission(BCnPermissionLevel.ENABLED);
		}
		else {
			result.setImportPermission(BCnPermissionLevel.DISABLED);
			result.setModifyPermission(BCnPermissionLevel.HIDDEN);
		}
		return result;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.MODIFY_ANFRAGE)
	public BCiAnfrageBezugItemOTO getAnfrageBezugItemInclVerification(BCiAnfrageBezugRequestITO aBezugRequest) {
		BCcKulanzEO kulanzEntity = this.resolveKulanzEntity4Request(aBezugRequest);
		BCiAnfrageBezugItemOTO result = this.anfrageCore.getAnfrageBezugItemInclVerification(
				aBezugRequest,
				kulanzEntity);
		return result;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.ANFRAGE_SECURITY_ACTION.MODIFY_ANFRAGE)
	public BCiAnfrageUpdateWrapperOTO updateEinzelfreigabe( BCiAnfrageFreigabeItemITO aFreigabeItem) {
		BCcKulanzEinzelfreigabeEO freigabeEntity = this.anfrageCore.getFreigabeEntity(aFreigabeItem.getIdAnfrageEinzelfreigabe());
		BCcKulanzEO kulanzEntity = freigabeEntity.getKulanz();

		this.checkAccessToDetail(kulanzEntity);

		// User with permission role VKF_KULANZ_BEARBEITEN fills Einzelfreigabe for another role
		if (!this.getSessionBenutzer().getCurrentBenutzerRole().getItemCode().equals(anfrageCore.getBenutzerGrp(aFreigabeItem.getBenutzerGrp().getId()).getItemCode())) {
//			if (anfrageCore.isAdminUser(this.getSessionBenutzer())) {
//				throw localizableException(
//						BCsLocalizator.getText(createDummyResourceKey("$$Es ist nicht möglich die Einzelfreigabe für eine andere Benutzerrolle zu hinterlegen.##")),
//						null,
//						BCnMessageType.WARNING);
//
//			}
//			else {
				throw illegalStateException("Der Nutzer darf nur seine Kulanz-Einzelfreigabe ändern.", null);
		//	}
		}

		this.anfrageCore.updateEinzelfreigabeValue(
				kulanzEntity.getStatus(),
				freigabeEntity,
				aFreigabeItem.getEinzelfreigabe(),
				getSessionBenutzer().getIdBenutzer(),
				aFreigabeItem.getChangeTimestamp());

		this.anfrageCore.updateKulanzEinzelfreigabe(freigabeEntity);

		BCcgdAnfrageUpdateWrapperOTO wrapperOTO = new BCcgdAnfrageUpdateWrapperOTO();
		wrapperOTO.setErrorMessage(null);
		// change status automatically to Freigegeben
		if (isAutomaticStatusChangeToFreigegebenAllowed(kulanzEntity)) {
			BCiAnfrageSaveInfoITO kulanzData = resolveKulanzUpdateRequestForFreigegeben(kulanzEntity);
			var updateOTO = this.updateKulanz(
					kulanzData);
			wrapperOTO.setErrorMessage(updateOTO.getError());

		}
		// change status automatically to Abgelehnt and send email
		else if (isAutomaticStatusChangeToAbgelehntAllowed(kulanzEntity)) {
			//temporary data for email check (only status fields are used)
			BCcgdAnfrageInfoITO newData = new BCcgdAnfrageInfoITO();
			newData.setStatus(BCnAnfrageStatus.ABGELEHNT);

//			BCiAnfrageEmailNotificationTO emailNotification = BCsAnfrageFacadeHelper.initializeEmailNotification();

			//setting the status and inserting the data
			kulanzEntity.setStatus(newData.getStatus());
			this.anfrageCore.updateKulanz(kulanzEntity);

			//String emailError = sendEmailsForKulanz(kulanzEntity, newData, emailNotification);
			wrapperOTO.setErrorMessage(null);

		}
		else {
			kulanzEntity.setOffeneFreigabe(this.anfrageCore.getOffeneFreigabeText(kulanzEntity));
			this.anfrageCore.updateKulanz(kulanzEntity);
		}
		wrapperOTO.setTimestamp(freigabeEntity.getChangeTimestamp());

		return wrapperOTO;
	}


	/**
	 * Status FERTIG_ZUR_FREIGABE can be changed to "Abgelehnt" when at least one Freigabe ist "Nein"
	 * and all freigaben are fullfilled
	 *
	 * @param aKulanzEntity Kulanz entity
	 * @return <code>true</code> if the status can be automatically changed to Abgelehnt, <code>false</code> otherwise.
	 */
	private boolean isAutomaticStatusChangeToAbgelehntAllowed(final BCcKulanzEO aKulanzEntity) {
		if (!BCnAnfrageStatus.FERTIG_ZUR_FREIGABE.equals(aKulanzEntity.getStatus())) {
			return false;
		}

		Set<Long> idBenutzerAlsErfasstVon = new HashSet<>();
		List<BCiAnfrageFreigabeItemOTO> aFreigabeList = this.anfrageCore.getFreigabeList(aKulanzEntity, false, aKulanzEntity.getKulanzAnlass(),this.getSessionBenutzer());
		boolean anyEinzelfreigabeFalse = false;
		boolean anyEinzelfreigabeUndefined = false;
		for (BCiAnfrageFreigabeItemOTO freigabeItem : aFreigabeList) {
			if (BCnTrueFalseUndefined.FALSE.equals(freigabeItem.getEinzelfreigabe())) {
				anyEinzelfreigabeFalse = true;
			}
			if (BCnTrueFalseUndefined.UNDEFINED.equals(freigabeItem.getEinzelfreigabe())) {
				anyEinzelfreigabeUndefined = true;
				break;
			}

			if (freigabeItem.getIdBenutzerAlsErfasstVon() != null) {
				idBenutzerAlsErfasstVon.add(freigabeItem.getIdBenutzerAlsErfasstVon());
			}
		}

		return !idBenutzerAlsErfasstVon.isEmpty() && anyEinzelfreigabeFalse && !anyEinzelfreigabeUndefined;
	}
	/**
	 * @param aKulanzEntity Kulanz entity
	 * @return <code>true</code> if the status can be automatically changed to Freigegeben, <code>false</code> otherwise.
	 */
	private boolean isAutomaticStatusChangeToFreigegebenAllowed(final BCcKulanzEO aKulanzEntity) {
		if (!BCnAnfrageStatus.FERTIG_ZUR_FREIGABE.equals(aKulanzEntity.getStatus())) {
			return false;
		}

		Set<Long> idBenutzerAlsErfasstVon = new HashSet<>();
		List<BCiAnfrageFreigabeItemOTO> freigabeList = this.anfrageCore.getFreigabeList(aKulanzEntity, false, aKulanzEntity.getKulanzAnlass(),this.getSessionBenutzer());

		for (BCiAnfrageFreigabeItemOTO freigabeItem : freigabeList) {
			if (!BCnTrueFalseUndefined.TRUE.equals(freigabeItem.getEinzelfreigabe())) {
				return false;
			}

			if (freigabeItem.getIdBenutzerAlsErfasstVon() != null) {
				idBenutzerAlsErfasstVon.add(freigabeItem.getIdBenutzerAlsErfasstVon());
			}
		}

		return idBenutzerAlsErfasstVon.size() > 1;
	}

	/**
	 * @param aKulanzEntity Kulanz entity
	 * @return request for automatic change of the Kulanz status to Freigegeben
	 */
	private BCiAnfrageSaveInfoITO resolveKulanzUpdateRequestForFreigegeben(BCcKulanzEO aKulanzEntity) {
		BCigdAnfrageSaveInfoITO kulanzData = new BCcgdAnfrageSaveInfoITO();
		kulanzData.setAnlass(aKulanzEntity.getKulanzAnlass() != null
				? BCsTOFactoryUtils.createLongAndStringITO(
				aKulanzEntity.getKulanzAnlass().getIdKulanzAnlass(),
				aKulanzEntity.getKulanzAnlass().getBezeichnung())
				: null);
		kulanzData.setBearbeiter(aKulanzEntity.getBenutzerAlsVkfBearbeiter() != null
				? new BCcgdCommonLongAndStringITO(
				aKulanzEntity.getBenutzerAlsVkfBearbeiter().getIdBenutzer(),
				StringUtils.trimWhitespace(
						aKulanzEntity.getBenutzerAlsVkfBearbeiter().getNachName() + " " + aKulanzEntity.getBenutzerAlsVkfBearbeiter().getVorName()))
				: null);



		kulanzData.setBemerkungList(new ArrayList<>());
		kulanzData.setBezugList(new ArrayList<>());
		kulanzData.setChangeTimestamp(aKulanzEntity.getChangeTimestamp());

		kulanzData.setFreigabeList(new ArrayList<>());
		kulanzData.setIdHaendler(aKulanzEntity.getHaendler() != null ? aKulanzEntity.getHaendler().getIdHaendler() : null);
		kulanzData.setIdAnfrage(aKulanzEntity.getIdKulanz());
		kulanzData.setLoesung(aKulanzEntity.getLoesung());
		kulanzData.setKulanzAnlassLoesung(aKulanzEntity.getKulanzAnlassLoesung() != null
				? BCsTOFactoryUtils.createLongAndStringITO(
				aKulanzEntity.getKulanzAnlassLoesung().getIdKulanzAnlassLoesung(),
				aKulanzEntity.getKulanzAnlassLoesung().getBezeichnung())
				: null);
		kulanzData.setStatus(BCnAnfrageStatus.FREIGEGEBEN);
		kulanzData.setIsUpdateFreigabeRequired(false);

		BCcRolleEO benutzerGrp = this.getUserRoleAsZustaendigForFreigegeben(aKulanzEntity.getKulanzAnlass());
		kulanzData.setZustaendig(BCsTOFactoryUtils.createLongAndStringITO(benutzerGrp.getIdRolle(), benutzerGrp.getBezeichnung()));

		return kulanzData;
	}
}



