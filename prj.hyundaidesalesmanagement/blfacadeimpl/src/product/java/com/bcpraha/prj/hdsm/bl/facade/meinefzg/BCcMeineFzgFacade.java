package com.bcpraha.prj.hdsm.bl.facade.meinefzg;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCcgdDataFilterITO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCcgdGridConfigFieldITO;
import com.bcpraha.common.common.grid.BCcgdGridConfigSortITO;
import com.bcpraha.common.common.grid.BCiGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigFieldOTO;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.common.BCsBeanUtils;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnGridLocation;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnMeineFzgGridViewType;
import com.bcpraha.prj.hdsm.bl.common.meinefzg.BCnMeineFzgBestellungPhase;
import com.bcpraha.prj.hdsm.bl.common.meinefzg.BCnMeineFzgPortletFilteringEntity;
import com.bcpraha.prj.hdsm.bl.common.meinefzg.BCnMeineFzgPreselectionType;
import com.bcpraha.prj.hdsm.bl.common.meinefzg.BCnMeineFzgTagenInterval;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.core.admin.BCiAdminTOHelper;
import com.bcpraha.prj.hdsm.bl.core.common.BCiRegionDistrictCore;
import com.bcpraha.prj.hdsm.bl.core.haendler.BCiHaendlerBasicInfoData;
import com.bcpraha.prj.hdsm.bl.core.haendler.BCiHaendlerCore;
import com.bcpraha.prj.hdsm.bl.core.haendler.BCiHaendlerTOHelper;
import com.bcpraha.prj.hdsm.bl.core.meinefzg.BCiMeineFzgCore;
import com.bcpraha.prj.hdsm.bl.core.meinefzg.BCiMeineFzgSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.meinefzg.BCiMeineFzgTOHelper;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.hdsm.common.to.admin.BCcgdDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCcgdRegionOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiDistriktTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiRegionOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiRegionTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonString4ComboOTO;
import com.bcpraha.prj.hdsm.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.hdsm.common.to.haendler.BCcgdHaendlerShortInfoOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerShortInfoOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCcgdMeineFzgPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCcgdMeineFzgPortletDataOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCcgdMeineFzgPortletDataRowOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCcgdMeineFzhBrowseExportOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCiMeineFzgBrowseItemOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCiMeineFzgBrowseOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCiMeineFzgPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCiMeineFzgPortletDataOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCiMeineFzgPortletDataRowOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCigdMeineFzgBrowseOTO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerVerantwortlichFuerDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerVerantwortlichFuerRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;

/**
 * <p>
 * Title: {@link BCcMeineFzgFacade}
 * </p>
 * <p>
 * Description: Facade for Meine Fahrzeuge module.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 30.10.2019 06:43:13
 */
@Transactional
@Service
public class BCcMeineFzgFacade extends BCcCommonFacade implements BCiMeineFzgFacade {

	@Autowired
	private BCiAdminTOHelper adminTOHelper;

	@Autowired
	private BCiHaendlerTOHelper haendlerTOHelper;

	@Autowired
	private BCiMeineFzgTOHelper meineFzgTOHelper;

	@Autowired
	private BCiHaendlerCore haendlerCore;

	@Autowired
	private BCiMeineFzgCore meineFzgCore;

	@Autowired
	private BCiRegionDistrictCore regionDistrictCore;

	@Autowired
	protected BCiMeineFzgSecurityResolver meineFzgSecurityResolver;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	@Autowired
	private BCcMeineFzhBrowseExportService meineFzhBrowseExportService;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEINE_FZG_SECURITY_ACTION.VIEW_BROWSE)
	public BCiMeineFzgBrowseOTO getBrowseData(BCiDataFilterITO<?> aDataFilter) {
		BCnPermissionLevel exportBrowsePermissionLevel = meineFzgSecurityResolver.resolveMeineFahrzeugeExportBrowsePermissionLevel(
				getSessionBenutzer());

		int jahr = Calendar.getInstance().get(Calendar.YEAR);
		Long currentIdHaendler = getSessionBenutzer().getCurrentIdHaendler();
		BCigdMeineFzgBrowseOTO meineFzgBrowseOTO = meineFzgCore.getBrowseData(aDataFilter, jahr, currentIdHaendler);
		meineFzgBrowseOTO.setMeineFzgListExportPermissionLevel(exportBrowsePermissionLevel);
		return meineFzgBrowseOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEINE_FZG_SECURITY_ACTION.VIEW_BROWSE)
	@SuppressWarnings("squid:S3776")
	public BCiGridConfigurationOTO modifyMeineFzgGridConfiguration(
			BCnMeineFzgGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration,
			BCnMeineFzgPortletFilteringEntity aFilteringEntity,
			String aFilterValue) {

		Calendar calendar = Calendar.getInstance();
		int jahr = calendar.get(Calendar.YEAR);
		Date today = calendar.getTime();

		boolean isCurrentBenutzerWithHaendlerRolle = getSessionBenutzer().getCurrentBenutzerRole().isHaendlerBenutzerRolle();

		/* HPTASK Stefan Felber 12.12 07:04:34 FIRST VALIDATE if given combination of input parameters is permitted. Single dealer is not allowed
		 *   to set filtering to regions, etc. Take logic from getPortletBasicInfo() where are already conditions which calculated allowed combinations of
		 * 	first and second component. */

		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridConfiguration.getSimpleCriteria();
		Set<String> excludedFieldSet = new HashSet<>();

		BCcFilterBinaryCondition<Date> zulassungErfassungDatum;
		BCcFilterBinaryCondition<Date> endkundeZulassung;
		BCcFilterBinaryCondition<String> verkaufstypCode;
		BCcFilterBinaryCondition<Integer> standtageSeitHaendlerAnkunft;
		BCcFilterBinaryCondition<BCnMeineFzgBestellungPhase> phaseBestellung;
		BCcFilterBinaryCondition<BCnMeineFzgTagenInterval> alterKlasseSeitHaendlerZulassung;
		BCcFilterBinaryCondition<BCnMeineFzgTagenInterval> standtageKlasseSeitFaktura;

		switch (aViewType) {
		case DEFAULT:
			BCcFilterBinaryCondition<Date> endkundeZulassungDatumIstNull = BCsFilterUtils.createCondition(
					BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ENDKUNDE_ZULASSUNG_DATUM,
					BCnComparisonOperator.IS_NULL,
					null);
			BCcFilterBinaryCondition<Boolean> bestellungStorniert = BCsFilterUtils.createCondition(
					BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.BESTELLUNG_STORNIERT,
					BCnComparisonOperator.EQUALS,
					false);
			logicalNode.getChildList().add(endkundeZulassungDatumIstNull);
			logicalNode.getChildList().add(bestellungStorniert);
			break;
		case MEINE_OFFENEN_BESTELLUNGEN:
			phaseBestellung = BCsFilterUtils.createCondition(
					BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PHASE_BESTELLUNG,
					BCnComparisonOperator.EQUALS,
					BCnMeineFzgBestellungPhase.BESTELLT);
			logicalNode.getChildList().add(phaseBestellung);
			break;
		case MEINE_LAGERBESTAND:
			phaseBestellung = BCsFilterUtils.createCondition(
					BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PHASE_BESTELLUNG,
					BCnComparisonOperator.EQUALS,
					BCnMeineFzgBestellungPhase.FAKTURIERT);
			logicalNode.getChildList().add(phaseBestellung);
			break;
		case MEINE_LAGERBESTAND_LESS:
			phaseBestellung = BCsFilterUtils.createCondition(
					BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PHASE_BESTELLUNG,
					BCnComparisonOperator.EQUALS,
					BCnMeineFzgBestellungPhase.FAKTURIERT);
			standtageKlasseSeitFaktura = BCsFilterUtils.createCondition(
					BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.STANDTAGE_KLASSE_SEIT_FAKTURA,
					BCnComparisonOperator.EQUALS,
					BCnMeineFzgTagenInterval.LESS_EQUAL_THAN_90_TAGE);
			logicalNode.getChildList().add(phaseBestellung);
			logicalNode.getChildList().add(standtageKlasseSeitFaktura);
			break;
		case MEINE_LAGERBESTAND_IN_BETWEEN:
			phaseBestellung = BCsFilterUtils.createCondition(
					BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PHASE_BESTELLUNG,
					BCnComparisonOperator.EQUALS,
					BCnMeineFzgBestellungPhase.FAKTURIERT);
			standtageKlasseSeitFaktura = BCsFilterUtils.createCondition(
					BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.STANDTAGE_KLASSE_SEIT_FAKTURA,
					BCnComparisonOperator.EQUALS,
					BCnMeineFzgTagenInterval.BETWEEN_91_TO_180_TAGE);
			logicalNode.getChildList().add(phaseBestellung);
			logicalNode.getChildList().add(standtageKlasseSeitFaktura);
			break;
		case MEINE_LAGERBESTAND_GREATER:
			phaseBestellung = BCsFilterUtils.createCondition(
					BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PHASE_BESTELLUNG,
					BCnComparisonOperator.EQUALS,
					BCnMeineFzgBestellungPhase.FAKTURIERT);
			standtageKlasseSeitFaktura = BCsFilterUtils.createCondition(
					BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.STANDTAGE_KLASSE_SEIT_FAKTURA,
					BCnComparisonOperator.EQUALS,
					BCnMeineFzgTagenInterval.GREATER_THAN_180_TAGE);
			logicalNode.getChildList().add(phaseBestellung);
			logicalNode.getChildList().add(standtageKlasseSeitFaktura);
			break;
		case MEINE_VFW:
			phaseBestellung = BCsFilterUtils.createCondition(
					BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PHASE_BESTELLUNG,
					BCnComparisonOperator.EQUALS,
					BCnMeineFzgBestellungPhase.ZUGELASSEN);
			endkundeZulassung = BCsFilterUtils.createCondition(
					BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ENDKUNDE_ZULASSUNG_DATUM,
					BCnComparisonOperator.IS_NULL,
					null);
			verkaufstypCode = BCsFilterUtils.createCondition(
					BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.VERKAUFSTYP_CODE,
					BCnComparisonOperator.EQUALS,
					"A3");
			logicalNode.getChildList().add(phaseBestellung);
			logicalNode.getChildList().add(endkundeZulassung);
			logicalNode.getChildList().add(verkaufstypCode);
			break;
		case MEINE_VFW_LESS:
			phaseBestellung = BCsFilterUtils.createCondition(
					BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PHASE_BESTELLUNG,
					BCnComparisonOperator.EQUALS,
					BCnMeineFzgBestellungPhase.ZUGELASSEN);
			endkundeZulassung = BCsFilterUtils.createCondition(
					BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ENDKUNDE_ZULASSUNG_DATUM,
					BCnComparisonOperator.IS_NULL,
					null);
			verkaufstypCode = BCsFilterUtils.createCondition(
					BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.VERKAUFSTYP_CODE,
					BCnComparisonOperator.EQUALS,
					"A3");
			alterKlasseSeitHaendlerZulassung = BCsFilterUtils.createCondition(
					BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ALTER_KLASSE_SEIT_HAENDLER_ZULASSUNG,
					BCnComparisonOperator.EQUALS,
					BCnMeineFzgTagenInterval.LESS_EQUAL_THAN_90_TAGE);
			logicalNode.getChildList().add(phaseBestellung);
			logicalNode.getChildList().add(endkundeZulassung);
			logicalNode.getChildList().add(verkaufstypCode);
			logicalNode.getChildList().add(alterKlasseSeitHaendlerZulassung);
			break;
		case MEINE_VFW_IN_BETWEEN:
			phaseBestellung = BCsFilterUtils.createCondition(
					BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PHASE_BESTELLUNG,
					BCnComparisonOperator.EQUALS,
					BCnMeineFzgBestellungPhase.ZUGELASSEN);
			endkundeZulassung = BCsFilterUtils.createCondition(
					BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ENDKUNDE_ZULASSUNG_DATUM,
					BCnComparisonOperator.IS_NULL,
					null);
			verkaufstypCode = BCsFilterUtils.createCondition(
					BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.VERKAUFSTYP_CODE,
					BCnComparisonOperator.EQUALS,
					"A3");
			alterKlasseSeitHaendlerZulassung = BCsFilterUtils.createCondition(
					BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ALTER_KLASSE_SEIT_HAENDLER_ZULASSUNG,
					BCnComparisonOperator.EQUALS,
					BCnMeineFzgTagenInterval.BETWEEN_91_TO_180_TAGE);
			logicalNode.getChildList().add(phaseBestellung);
			logicalNode.getChildList().add(endkundeZulassung);
			logicalNode.getChildList().add(verkaufstypCode);
			logicalNode.getChildList().add(alterKlasseSeitHaendlerZulassung);
			break;
		case MEINE_VFW_GREATER:
			phaseBestellung = BCsFilterUtils.createCondition(
					BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PHASE_BESTELLUNG,
					BCnComparisonOperator.EQUALS,
					BCnMeineFzgBestellungPhase.ZUGELASSEN);
			endkundeZulassung = BCsFilterUtils.createCondition(
					BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ENDKUNDE_ZULASSUNG_DATUM,
					BCnComparisonOperator.IS_NULL,
					null);
			verkaufstypCode = BCsFilterUtils.createCondition(
					BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.VERKAUFSTYP_CODE,
					BCnComparisonOperator.EQUALS,
					"A3");
			alterKlasseSeitHaendlerZulassung = BCsFilterUtils.createCondition(
					BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ALTER_KLASSE_SEIT_HAENDLER_ZULASSUNG,
					BCnComparisonOperator.EQUALS,
					BCnMeineFzgTagenInterval.GREATER_THAN_180_TAGE);
			logicalNode.getChildList().add(phaseBestellung);
			logicalNode.getChildList().add(endkundeZulassung);
			logicalNode.getChildList().add(verkaufstypCode);
			logicalNode.getChildList().add(alterKlasseSeitHaendlerZulassung);
			break;
		case BESTAND_GESAMT:
			endkundeZulassung = BCsFilterUtils.createCondition(
					BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ENDKUNDE_ZULASSUNG_DATUM,
					BCnComparisonOperator.IS_NULL,
					null);
			standtageSeitHaendlerAnkunft = BCsFilterUtils.createCondition(
					BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.STANDTAGE_SEIT_HAENDLER_ANKUNFT,
					BCnComparisonOperator.GREATER_THAN,
					90);
			logicalNode.getChildList().add(endkundeZulassung);
			logicalNode.getChildList().add(standtageSeitHaendlerAnkunft);
			break;
		case MEINE_RETAILS:
			zulassungErfassungDatum = BCsFilterUtils.createCondition(
					BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ZULASSUNG_ERFASSUNG_DATUM,
					BCnComparisonOperator.GREATER_THAN_OR_EQUALS,
					BCsCommonUtils.getStartOfYear(jahr));
			logicalNode.getChildList().add(zulassungErfassungDatum);
			break;
		case CAR_LINK_BESTELLNUMMER:
			BCcFilterBinaryCondition<String> bestellungnummer = BCsFilterUtils.createCondition(
					BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.BESTELLUNG_NUMMER,
					BCnComparisonOperator.EQUALS,
					aFilterValue);
			logicalNode.getChildList().add(bestellungnummer);
			break;
		default:
			throw BCsExceptionFactory.illegalArgumentException("Unsupported view type [" + aViewType + "]", null);
		}

		// ----------------------------------
		// Restrictions selected in portlet
		// ----------------------------------

		String filteringFieldName = null;
		String filteringCriteria = aFilterValue;

		// BCnMeineFzgPortletFilteringEntity.HAENDLERNETZ_GESAMT
		// no special filtering

		if (BCnMeineFzgPortletFilteringEntity.REGION == aFilteringEntity) {
			filteringFieldName = BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.REGION;
			for (BCcRegionEO region : regionDistrictCore.getAvailableRegionList()) {
				Long idFilterRegion = Long.valueOf(aFilterValue);
				if (region.getIdRegion().equals(idFilterRegion)) {
					filteringCriteria = region.getName();
				}
			}

		}
		else if (BCnMeineFzgPortletFilteringEntity.DISTRIKT == aFilteringEntity) {
			filteringFieldName = BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.DISTRIKT;
			for (BCcDistriktEO distrikt : regionDistrictCore.getAvailableDistriktList()) {
				Long idFilterDistrikt = Long.valueOf(aFilterValue);
				if (distrikt.getIdDistrikt().equals(idFilterDistrikt)) {
					filteringCriteria = distrikt.getCodeName();
				}
			}
		}
		else if (BCnMeineFzgPortletFilteringEntity.HAENDLER_GRUPPE == aFilteringEntity) {
			filteringFieldName = BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HAUPT_HAENDLER_NUMMER;
			if (isCurrentBenutzerWithHaendlerRolle) {
				// Find Haupt haendler
				BCiHaendlerBasicInfoData haendlerBasicInfoData = haendlerCore.getHaendlerBasicInfoData(
						getSessionBenutzer().getCurrentIdHaendler(),
						jahr,
						today,
						null,
						false);
				filteringCriteria = haendlerBasicInfoData.getHauptHaendler().getNummer();
			}
		}
		else if (BCnMeineFzgPortletFilteringEntity.HAENDLER == aFilteringEntity) {
			filteringFieldName = BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HAENDLER_NUMMER;
		}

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

		// ---------------------------------------
		// Hide and set Optional/Standard fields
		// ---------------------------------------

		if (isCurrentBenutzerWithHaendlerRolle) {
			// Hide columns for user with role category of "Haendler=Dealer"
			excludedFieldSet.add(BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.REGION);
			excludedFieldSet.add(BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.DISTRIKT);
			excludedFieldSet.add(BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HAUPT_HAENDLER_NUMMER);
			excludedFieldSet.add(BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HAUPT_HAENDLER_NAME);
		}

		// Set column Kundenname as Standard for user with role category of "Haendler=Dealer"
		List<BCiGridConfigFieldOTO> fieldList = aGridConfiguration.getFields();
		fieldList.forEach(aBCiGridConfigFieldOTO -> {
			if (aBCiGridConfigFieldOTO.getName().equals(BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ENDKUNDE_NAME)
					&& aBCiGridConfigFieldOTO instanceof BCigdGridConfigFieldOTO) {
				((BCigdGridConfigFieldOTO) aBCiGridConfigFieldOTO).setIsSelected(isCurrentBenutzerWithHaendlerRolle);
			}
		});

		// ----------------------------------
		// Resolve fields
		// ----------------------------------

		modifyGridConfiguration(aGridConfiguration, null, excludedFieldSet, null);

		return aGridConfiguration;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEINE_FZG_SECURITY_ACTION.EXPORT_BROWSE)
	public String getMeineFzgBrowseExportAsyncProcess(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter) {
		int jahr = Calendar.getInstance().get(Calendar.YEAR);
		Long currentIdHaendler = getSessionBenutzer().getCurrentIdHaendler();
		return getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Long>) aProcessTask -> createMeineFzgBrowseExport(
						aFilter,
						aProcessTask,
						jahr,
						currentIdHaendler));
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEINE_FZG_SECURITY_ACTION.VIEW_BROWSE)
	public List<BCiCommonString4ComboOTO> getPossibleTextValuesForRegion() {
		List<BCiKeyValueOTO<String, String>> keyValueValues =
				meineFzgCore.getPossibleValuesFor(BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.REGION);
		return meineFzgTOHelper.convertKeyValueListToStringList(keyValueValues);
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEINE_FZG_SECURITY_ACTION.VIEW_BROWSE)
	public List<BCiCommonString4ComboOTO> getPossibleTextValuesForDistrict() {
		List<BCiKeyValueOTO<String, String>> keyValueValues =
				meineFzgCore.getPossibleValuesFor(BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.DISTRIKT);
		return meineFzgTOHelper.convertKeyValueListToStringList(keyValueValues);
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEINE_FZG_SECURITY_ACTION.VIEW_BROWSE)
	public List<BCiCommonString4ComboOTO> getPossibleTextValuesForModellGruppe() {
		List<BCiKeyValueOTO<String, String>> keyValueValues =
				meineFzgCore.getPossibleValuesFor(BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.MODELL_GRUPPE_NAME);
		return meineFzgTOHelper.convertKeyValueListToStringList(keyValueValues);
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEINE_FZG_SECURITY_ACTION.VIEW_BROWSE)
	public List<BCiCommonString4ComboOTO> getPossibleTextValuesForModellName() {
		List<BCiKeyValueOTO<String, String>> keyValueValues =
				meineFzgCore.getPossibleValuesFor(BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.MODELL_NAME);
		return meineFzgTOHelper.convertKeyValueListToStringList(keyValueValues);
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEINE_FZG_SECURITY_ACTION.VIEW_BROWSE)
	public List<BCiCommonString4ComboOTO> getPossibleTextValuesForAuftragsart() {
		List<BCiKeyValueOTO<String, String>> keyValueValues =
				meineFzgCore.getPossibleValuesFor(BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.AUFTRAGSART);
		return meineFzgTOHelper.convertKeyValueListToStringList(keyValueValues);
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEINE_FZG_SECURITY_ACTION.VIEW_BROWSE)
	public List<BCiKeyValueOTO<String, String>> getPossibleValuesForBestellungPhase() {
		return meineFzgCore.getPossibleValuesBestellungPhase();
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEINE_FZG_SECURITY_ACTION.VIEW_BROWSE)
	public List<BCiCommonString4ComboOTO> getPossibleTextValuesForBestellungStatus() {
		List<BCiKeyValueOTO<String, String>> keyValueValues =
				meineFzgCore.getPossibleValuesFor(BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.STATUS_BESTELLUNG);
		return meineFzgTOHelper.convertKeyValueListToStringList(keyValueValues);
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEINE_FZG_SECURITY_ACTION.VIEW_BROWSE)
	public List<BCiKeyValueOTO<String, String>> getPossibleValuesForStandtageKlasseSeitFaktura() {
		return meineFzgCore.getPossibleValuesTagenInterval();
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEINE_FZG_SECURITY_ACTION.VIEW_BROWSE)
	public List<BCiCommonString4ComboOTO> getPossibleTextValuesForVerkaufstypCode() {
		List<BCiKeyValueOTO<String, String>> keyValueValues =
				meineFzgCore.getPossibleValuesFor(BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.VERKAUFSTYP_CODE);
		return meineFzgTOHelper.convertKeyValueListToStringList(keyValueValues);
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEINE_FZG_SECURITY_ACTION.VIEW_BROWSE)
	public List<BCiCommonString4ComboOTO> getPossibleTextValuesForVerkaufstyp() {
		List<BCiKeyValueOTO<String, String>> keyValueValues =
				meineFzgCore.getPossibleValuesFor(BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.VERKAUFSTYP_NAME);
		return meineFzgTOHelper.convertKeyValueListToStringList(keyValueValues);
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEINE_FZG_SECURITY_ACTION.VIEW_BROWSE)
	public List<BCiCommonString4ComboOTO> getPossibleTextValuesForEndkundeVerkaufstypCode() {
		List<BCiKeyValueOTO<String, String>> keyValueValues =
				meineFzgCore.getPossibleValuesFor(BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ENDKUNDE_VERKAUFSTYP_CODE);
		return meineFzgTOHelper.convertKeyValueListToStringList(keyValueValues);
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEINE_FZG_SECURITY_ACTION.VIEW_BROWSE)
	public List<BCiCommonString4ComboOTO> getPossibleTextValuesForEndkundeVerkaufstyp() {
		List<BCiKeyValueOTO<String, String>> keyValueValues =
				meineFzgCore.getPossibleValuesFor(BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ENDKUNDE_VERKAUFSTYP_NAME);
		return meineFzgTOHelper.convertKeyValueListToStringList(keyValueValues);
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEINE_FZG_SECURITY_ACTION.VIEW_BROWSE)
	public List<BCiKeyValueOTO<String, String>> getPossibleValuesForAlterKlasseSeitHaendlerZulassung() {
		return meineFzgCore.getPossibleValuesTagenInterval();
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEINE_FZG_SECURITY_ACTION.VIEW_BROWSE)
	public List<BCiCommonString4ComboOTO> getPossibleTextValuesForKundenvertragsart() {
		List<BCiKeyValueOTO<String, String>> keyValueValues =
				meineFzgCore.getPossibleValuesFor(BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.KUNDENVERTRAG_ART);
		return meineFzgTOHelper.convertKeyValueListToStringList(keyValueValues);
	}

	// --------------------------------------------------------------------------
	// Portlet
	// --------------------------------------------------------------------------

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEINE_FZG_SECURITY_ACTION.VIEW_MEINE_FAHRZEUGE_PORTLET)
	public BCiMeineFzgPortletBasicInfoOTO getPortletBasicInfo() {

		Date today = new Date();
		BCnBenutzerRolle currentBenutzerRole = getSessionBenutzer().getCurrentBenutzerRole();
		LinkedList<BCnMeineFzgPortletFilteringEntity> listAllowedFilteringEntities = meineFzgTOHelper.fillAllowedFilteringEntitiesForUserRolle(
				new LinkedList<>(),
				currentBenutzerRole);
		LinkedList<BCiKeyValueOTO<String, String>> filteringEntities = meineFzgTOHelper.convertAllowedFilteringEntitiesForUserRolle(
				new LinkedList<>(),
				listAllowedFilteringEntities);

		BCnPermissionLevel firstComponentPermission = BCnPermissionLevel.ENABLED;
		List<BCigdKeyValueOTO<BCnMeineFzgPortletFilteringEntity, BCnPermissionLevel>> secondComponentPermissions = new ArrayList<>();
		meineFzgTOHelper.fillSecondComponentPermissions(secondComponentPermissions, listAllowedFilteringEntities);

		BCnMeineFzgPortletFilteringEntity defaultValueForFirstComponent;
		BCigdKeyValueOTO<String, String> defaultValueForSecondComponent = null;

		switch (currentBenutzerRole) {
		case DISTRICT_DIRECTOR:
			/////////////////////////////////////////////////////////
			// Processing for DL = DISTRICT_DIRECTOR
			/////////////////////////////////////////////////////////

			// First component default value is Distrikt
			defaultValueForFirstComponent = BCnMeineFzgPortletFilteringEntity.DISTRIKT;

			// Second component default value is Distrikt that the user is responsible for.
			// In the case he is responsible for more than 1 district, the system preselects the district with the lowest code
			List<BCcBenutzerVerantwortlichFuerDistriktEO> allBenutzerDistrikt = regionDistrictCore.findAllBenutzerDistrikt(
					getSessionBenutzer().getIdBenutzer());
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
			defaultValueForFirstComponent = BCnMeineFzgPortletFilteringEntity.REGION;

			// Second component default value is Region that the user is responsible for.
			// In the case he is responsible for more than 1 district, the system preselects the district with the lowest code
			List<BCcBenutzerVerantwortlichFuerRegionEO> allBenutzerRegion = regionDistrictCore.findAllBenutzerRegion(
					getSessionBenutzer().getIdBenutzer());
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
		case INTERNAL_DEPARTMENTS_PRAEMIEN:
		case INTERNAL_DEPARTMENTS_ADMIN:
		case SYS_ADM:
			/////////////////////////////////////////////////////////
			// Processing users with role of the category "HMD"
			/////////////////////////////////////////////////////////

			// First component default value is Haendlernetz gesamt
			defaultValueForFirstComponent = BCnMeineFzgPortletFilteringEntity.HAENDLERNETZ_GESAMT;

			break;
		case DEALER:

			// Get list of Haendler in gruppe
			int jahr = Calendar.getInstance().get(Calendar.YEAR);
			List<Long> haendlerList = haendlerCore.getHaendlerListOfHaendlerInTheSameHaendlerGrp(
					jahr,
					getSessionBenutzer().getCurrentIdHaendler());

			if (haendlerList.size() > 1) {
				// -----------------------------------------
				// Is member of the Haendler Gruppe
				// -----------------------------------------

				secondComponentPermissions.forEach(entry -> {
					if (entry.getId() == BCnMeineFzgPortletFilteringEntity.HAENDLER_GRUPPE) {
						entry.setText(BCnPermissionLevel.HIDDEN);
					}
				});

				// First component default value is Haendler
				defaultValueForFirstComponent = BCnMeineFzgPortletFilteringEntity.HAENDLER;

				// Second component is per default the dealer number of the logged in user
				BCiHaendlerBasicInfoData haendlerBasicInfoData = haendlerCore.getHaendlerBasicInfoData(
						getSessionBenutzer().getCurrentIdHaendler(),
						jahr,
						today,
						null,
						false);
				defaultValueForSecondComponent = new BCcgdKeyValueOTO<>();
				defaultValueForSecondComponent.setId(haendlerBasicInfoData.getHaendlerEO().getNummer());
				defaultValueForSecondComponent.setText(null);

			}
			else {
				// -----------------------------------------
				// Is not member of the Haendler Gruppe
				// -----------------------------------------

				firstComponentPermission = BCnPermissionLevel.HIDDEN;
				secondComponentPermissions = new ArrayList<>(); // return empty list

				defaultValueForFirstComponent = null;
				defaultValueForSecondComponent = null;
			}
			break;
		default:
			throw BCsExceptionFactory.illegalArgumentException("Unsupported Benutzer Rolle", null);
		}

		return meineFzgTOHelper.fillPortletBasicInfo(
				new BCcgdMeineFzgPortletBasicInfoOTO(),
				firstComponentPermission,
				new ArrayList<>(secondComponentPermissions),
				defaultValueForFirstComponent,
				defaultValueForSecondComponent,
				filteringEntities);
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEINE_FZG_SECURITY_ACTION.VIEW_MEINE_FAHRZEUGE_PORTLET)
	public BCiMeineFzgPortletDataOTO getPortletData(BCnMeineFzgPortletFilteringEntity aFilteringEntity, String aSecondComponentValue) {

		int jahr = Calendar.getInstance().get(Calendar.YEAR);
		Long currentIdHaendler = getSessionBenutzer().getCurrentIdHaendler();

		BCcgdMeineFzgPortletDataOTO portletDataOTO = new BCcgdMeineFzgPortletDataOTO();
		List<BCiMeineFzgPortletDataRowOTO> rows = new ArrayList<>();
		for (BCnMeineFzgPreselectionType preselection : BCnMeineFzgPreselectionType.values()) {
			rows.add(countPortletRow(jahr, currentIdHaendler, preselection, aFilteringEntity, aSecondComponentValue));
		}
		portletDataOTO.setRows(rows);
		return portletDataOTO;
	}

	private BCiMeineFzgPortletDataRowOTO countPortletRow(
			int aJahr,
			Long aCurrentIdHaendler,
			BCnMeineFzgPreselectionType aPreselectionType,
			BCnMeineFzgPortletFilteringEntity aFilteringEntity,
			String aSecondComponentValue) {

		BCiGridConfigurationOTO gridConfiguration = this.configurationManager.loadFullConfiguration(
				BCnGridLocation.MEINE_FZG_GRID,
				aPreselectionType.getGridViewType().getProgramCode(), null);

		gridConfiguration = this.modifyMeineFzgGridConfiguration(
				aPreselectionType.getGridViewType(),
				gridConfiguration,
				aFilteringEntity,
				aSecondComponentValue);

		Long count = meineFzgCore.getBrowseItemListCount(
				convertGridConfigurationOtoToDataFilterIto(gridConfiguration, aPreselectionType.getGridViewType().getProgramCode()),
				aJahr,
				aCurrentIdHaendler);

		return meineFzgTOHelper.fillPortletDataRow(
				new BCcgdMeineFzgPortletDataRowOTO(),
				aPreselectionType,
				aFilteringEntity,
				aSecondComponentValue,
				String.valueOf(count));
	}

	private BCiDataFilterITO<String> convertGridConfigurationOtoToDataFilterIto(
			final BCiGridConfigurationOTO aGridConfiguration,
			final String aProgramCode) {

		BCigdDataFilterITO<String> result = new BCcgdDataFilterITO<>();

		result.setAdvancedCriteria(aGridConfiguration.getAdvancedCriteria());
		result.setFields(BCsBeanUtils.copyListObjects(
				BCcgdGridConfigFieldITO.class,
				aGridConfiguration.getFields()));
		result.setGridConfigCode(aProgramCode);
		result.setIdGridConfig(aGridConfiguration.getIdGridConfig());
		result.setName(aGridConfiguration.getName());
		result.setRecordCount(aGridConfiguration.getRecordCount());
		result.setSimpleCriteria(aGridConfiguration.getSimpleCriteria());
		result.setSort(BCsBeanUtils.copyListObjects(
				BCcgdGridConfigSortITO.class,
				aGridConfiguration.getSort()));
		result.setStartIndex(0);

		return result;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEINE_FZG_SECURITY_ACTION.FILTER_BY_REGION_IN_PORTLET)
	public List<BCiRegionOTO> getRegionList() {
		List<BCiRegionOTO> regionList = new ArrayList<>();
		List<BCcRegionEO> availableRegionList = regionDistrictCore.getAvailableRegionList();
		availableRegionList.forEach(region -> regionList.add(adminTOHelper.fillRegionOTO(new BCcgdRegionOTO(), region)));
		regionList.sort(Comparator.comparing(BCiRegionTO::getName));
		return regionList;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEINE_FZG_SECURITY_ACTION.FILTER_BY_DISTRICT_IN_PORTLET)
	public List<BCiDistriktOTO> getDistriktList() {
		List<BCiDistriktOTO> distriktList = new ArrayList<>();
		List<BCcDistriktEO> availableDistriktList = regionDistrictCore.getAvailableDistriktList();
		availableDistriktList.forEach(distrikt -> distriktList.add(adminTOHelper.fillDistrictOTO(new BCcgdDistriktOTO(), distrikt)));
		distriktList.sort(Comparator.comparing(BCiDistriktTO::getCode));
		return distriktList;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEINE_FZG_SECURITY_ACTION.SEARCH_HAENDLER_IN_PORTLET)
	public List<BCiHaendlerShortInfoOTO> getHaendlerListByCriteria(
			String aSearchedHaendler,
			BCnMeineFzgPortletFilteringEntity aFilteringEntity) {

		int jahr = Calendar.getInstance().get(Calendar.YEAR);
		Date today = new Date();
		List<BCcHaendlerEO> haendlerListByCriteria = new ArrayList<>();

		BCnBenutzerRolle currentBenutzerRole = getSessionBenutzer().getCurrentBenutzerRole();

		if (BCnBenutzerRolle.DEALER == currentBenutzerRole) {

			// Get haupt haendler from haendler basic info.
			BCiHaendlerBasicInfoData haendlerBasicInfoData = haendlerCore.getHaendlerBasicInfoData(
					getSessionBenutzer().getCurrentIdHaendler(),
					jahr,
					today,
					null,
					false);
			BCcHaendlerEO hauptHaendler = haendlerBasicInfoData.getHauptHaendler();

			// If user is logged in as dealer
			if (BCnMeineFzgPortletFilteringEntity.HAENDLER == aFilteringEntity) {
				haendlerListByCriteria = getDaoManager().getHaendlerDAO().findHaendlerListByCriteria(
						jahr,
						aSearchedHaendler,
						hauptHaendler.getIdHaendler());
			}
			else if (BCnMeineFzgPortletFilteringEntity.HAENDLER_GRUPPE == aFilteringEntity) {
				haendlerListByCriteria.add(hauptHaendler);
			}

		}
		else {

			if (BCnMeineFzgPortletFilteringEntity.HAENDLER_GRUPPE == aFilteringEntity) {
				haendlerListByCriteria = getDaoManager().getHaendlerDAO().findHaendlerGruppeListByCriteria(jahr, aSearchedHaendler);
			}
			else {
				haendlerListByCriteria = getDaoManager().getHaendlerDAO().findHaendlerListByCriteria(jahr, aSearchedHaendler);
			}

		}

		List<BCiHaendlerShortInfoOTO> haendlerShortInfoOTOS = new ArrayList<>();
		haendlerListByCriteria.forEach(haendlerEO ->
				haendlerShortInfoOTOS.add(haendlerTOHelper.fillHaendlerShortList(new BCcgdHaendlerShortInfoOTO(), haendlerEO))
		);
		return haendlerShortInfoOTOS;
	}

	// ----------------------------------------------------------------------------------------------
	// Internal routines
	// ----------------------------------------------------------------------------------------------

	/**
	 * Create Meine fahrzeuge browse export
	 *
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private Long createMeineFzgBrowseExport(
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<Long> aProcessTask,
			int aJahr,
			Long aCurrentIdHaendler) {

		List<Object[]> reportObjectList = new ArrayList<>();
		var data = meineFzgCore.getBrowseExportData(aFilter, aJahr, aCurrentIdHaendler);

		for(var dataItem: data) {
			reportObjectList.add(getMeineFzgBrowseExportObjectArray(dataItem));
		}

		Map<Integer,String> header = new HashMap<>();
		Integer count =1;
		for(var item: aFilter.getExportedFields()){
			header.put(count++,item.getName());
		}

		var report = new BCcgdMeineFzhBrowseExportOTO();
		report.setBrowseExportData(reportObjectList);
		report.setHeader(header);
		var date = Calendar.getInstance().getTime();
		report.setReportErstellt(date);

		Long docId = getDataReportExecutor().generateReport(
				meineFzhBrowseExportService,
				aProcessTask,
				() -> report);

		return docId;
	}

	private Object[] getMeineFzgBrowseExportObjectArray(BCiMeineFzgBrowseItemOTO aReportItem) {
		Object[] rptObjArr = new Object[85];
		int index = 0;

		rptObjArr[index++] = aReportItem.getRegion();
		rptObjArr[index++] = aReportItem.getDistrikt();
		rptObjArr[index++] = aReportItem.getHaendlerNummer();
		rptObjArr[index++] = aReportItem.getHaendlerName();
		rptObjArr[index++] = aReportItem.getHauptHaendlerNummer();
		rptObjArr[index++] = aReportItem.getHauptHaendlerName();
		rptObjArr[index++] = aReportItem.getHauptPoolingHaendlerNummer();
		rptObjArr[index++] = aReportItem.getHauptPoolingHaendlerName();
		rptObjArr[index++] = aReportItem.getFgn();
		rptObjArr[index++] = aReportItem.getBestellungNummer();
		rptObjArr[index++] = aReportItem.getModellGruppeName();
		rptObjArr[index++] = aReportItem.getModellName();
		rptObjArr[index++] = aReportItem.getModellBezeichnung();
		rptObjArr[index++] = aReportItem.getModellCode();
		rptObjArr[index++] = aReportItem.getFscCode();
		rptObjArr[index++] = aReportItem.getModellJahr();
		rptObjArr[index++] = aReportItem.getAusstattungVariante();
		rptObjArr[index++] = aReportItem.getFarbeAussen();
		rptObjArr[index++] = aReportItem.getFarbeInnen();
		rptObjArr[index++] = aReportItem.getKraftstoffart();
		rptObjArr[index++] = aReportItem.getMotorisierung();
		rptObjArr[index++] = aReportItem.getGetriebe();
		rptObjArr[index++] = aReportItem.getAusstattung();
		rptObjArr[index++] = aReportItem.getAuftragsart();
		rptObjArr[index++] = aReportItem.getPhaseBestellung();
		rptObjArr[index++] = aReportItem.getStatusBestellung();
		rptObjArr[index++] = aReportItem.getStatusDatumVon();
		rptObjArr[index++] = aReportItem.getBestellungDatum();
		rptObjArr[index++] = aReportItem.getHaendlerNummerAlsBestellung();
		rptObjArr[index++] = aReportItem.getHaendlerNameAlsBestellung();
		rptObjArr[index++] = aReportItem.getAllokationDatum();
		rptObjArr[index++] = aReportItem.getWunschLieferDatum();
		rptObjArr[index++] = aReportItem.getBestellungStorniert();
		rptObjArr[index++] = aReportItem.getBestellungStornoDatum();
		rptObjArr[index++] = aReportItem.getProductionDatum();
		rptObjArr[index++] = aReportItem.getAnkunftImporteurDatum();
		rptObjArr[index++] = aReportItem.getAnkunftHaendlerDatum();
		rptObjArr[index++] = aReportItem.getFakturaDatum();
		rptObjArr[index++] = aReportItem.getStandtageSeitFaktura();
		rptObjArr[index++] = aReportItem.getStandtageKlasseSeitFaktura();
		rptObjArr[index++] = aReportItem.getHaendlerNummerAlsFaktura();
		rptObjArr[index++] = aReportItem.getHaendlerNameAlsFaktura();
		rptObjArr[index++] = aReportItem.getRechnungNummer();
		rptObjArr[index++] = aReportItem.getUpe();
		rptObjArr[index++] = aReportItem.getHep();
		rptObjArr[index++] = aReportItem.getFakturaStorniertOderRuecknahme();
		rptObjArr[index++] = aReportItem.getFakturaStornoDatum();
		rptObjArr[index++] = aReportItem.getKfzRuecknahmeDatum();
		rptObjArr[index++] = aReportItem.getKundenvertragDatum();
		rptObjArr[index++] = aReportItem.getKundenvertragErfassungDatum();
		rptObjArr[index++] = aReportItem.getKundenvertragArt();
		rptObjArr[index++] = aReportItem.getZulassungDatum();
		rptObjArr[index++] = aReportItem.getZulassungErfassungDatum();
		rptObjArr[index++] = aReportItem.getHaendlerNummerAlsZulassung();
		rptObjArr[index++] = aReportItem.getHaendlerNameAlsZulassung();
		rptObjArr[index++] = aReportItem.getVerkaufstypCode();
		rptObjArr[index++] = aReportItem.getVerkaufstypName();
		rptObjArr[index++] = aReportItem.getKfzKennzeichen();
		rptObjArr[index++] = aReportItem.getVerkaeuferId();
		rptObjArr[index++] = aReportItem.getVerkaeuferName();
		rptObjArr[index++] = aReportItem.getEndkundeName();
		rptObjArr[index++] = aReportItem.getGrosskundeNummer();
		rptObjArr[index++] = aReportItem.getEndkundeZulassungDatum();
		rptObjArr[index++] = aReportItem.getEndkundeZulassungErfassungDatum();
		rptObjArr[index++] = aReportItem.getEndkundeVerkaufstypCode();
		rptObjArr[index++] = aReportItem.getEndkundeVerkaufstypName();
		rptObjArr[index++] = aReportItem.getAlterSeitHaendlerZulassung();
		rptObjArr[index++] = aReportItem.getAlterKlasseSeitHaendlerZulassung();
		rptObjArr[index++] = aReportItem.getStandtageSeitHaendlerAnkunft();

		rptObjArr[index++] = aReportItem.getPlannedRegDateVin();
		rptObjArr[index++] = aReportItem.getPlannedRegTypeVin();
		rptObjArr[index++] = aReportItem.getPlannedRegAsapFlagVin();
		rptObjArr[index++] = aReportItem.getPlannedRegDateOrder();
		rptObjArr[index++] = aReportItem.getPlannedRegTypeOrder();
		rptObjArr[index++] = aReportItem.getPlannedRegAsapFlagOrder();
		rptObjArr[index++] = aReportItem.getRequestedDeliveryDate();
		rptObjArr[index++] = aReportItem.getVehicleLocationDescription();
		rptObjArr[index++] = aReportItem.getPrimaryStatus();
		rptObjArr[index++] = aReportItem.getPrimaryStatusDescription();
		rptObjArr[index++] = aReportItem.getSecondaryStatus();
		rptObjArr[index++] = aReportItem.getSecondaryStatusDescription();
		rptObjArr[index++] = aReportItem.getEtaDate();
		rptObjArr[index++] = aReportItem.getProductionStatus();
		rptObjArr[index++] = aReportItem.getExtColorCode();
		rptObjArr[index++] = aReportItem.getIntColorCode();


		return rptObjArr;
	}

}
