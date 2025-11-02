package com.bcpraha.prj.psafs.bl.core.extsys.arcad;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.data.BCcArcadActorZone;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.data.BCiArcadActorZone;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.data.BCnExternalArcadAssignmentDataType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.arcad.BCiArcadDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcArcadActorZoneEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalArcadActorZoneImportProvider}
 * </p>
 * <p>
 * Description: External arcad actor zone import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.10.2020 9:33
 */
@Service
public class BCcExternalArcadActorZoneImportProvider extends BCcExternalArcadCommonAssigmentImportProvider<BCiArcadActorZone>
		implements BCiExternalArcadActorZoneImportProvider {

	private static final Map<String, Function<BCiArcadActorZone, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiArcadActorZone, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiArcadActorZone::getCodePaysGes);
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MANDANT,
				BCiArcadActorZone::getCodeMarque);
		map.put(
				BCcgEntityMetadata.ARCAD_ACTOR_ZONE_EO.RRDI_NUMBER,
				BCiArcadActorZone::getCodeActeur);
		map.put(
				BCcgEntityMetadata.ARCAD_ACTOR_ZONE_EO.ZONE_CODE,
				BCiArcadActorZone::getCodeSecteur);
		map.put(
				BCcgEntityMetadata.ARCAD_ACTOR_ZONE_EO.NATURE_CODE,
				BCiArcadActorZone::getCodeNature);
		map.put(
				BCcgEntityMetadata.ARCAD_ACTOR_ZONE_EO.CREATED_AT,
				BCiArcadActorZone::getDateCreat);
		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected void importData(
			BCcDataId aMarketMandantId,
			BCiArcadActorZone aImportData,
			List<String> aDataIdent,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalArcadAssignmentImportResultContext aImportResultContext,
			BCiExternalArcadAssignmentImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiArcadDAO arcadDAO = daoManager.getArcadDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcArcadActorZoneEO arcadActorZoneEO = arcadDAO.findArcadActorZone(
				aMarketMandantId,
				aImportData.getCodeActeur(),
				aImportData.getCodeSecteur(),
				aImportData.getCodeDr(),
				aImportData.getCodeNature(),
				aImportData.getDateCreat());

		if (arcadActorZoneEO == null) {
			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

			arcadActorZoneEO = new BCcArcadActorZoneEO();
			arcadActorZoneEO.setMarketMandant(marketMandantEO);
			arcadActorZoneEO.setRrdiNumber(aImportData.getCodeActeur());
			arcadActorZoneEO.setZoneCode(aImportData.getCodeSecteur());
			arcadActorZoneEO.setRegionCode(aImportData.getCodeDr());
			arcadActorZoneEO.setNatureCode(aImportData.getCodeNature());
			arcadActorZoneEO.setCreatedAt(aImportData.getDateCreat());

			fillActorZone(aImportData, arcadActorZoneEO, aExternalSystemLogEO);

			validateAndInsert(arcadActorZoneEO, aDataIdent, arcadDAO::insertArcadActorZone, aImportResultContext, aImportResult);
		}
		else {

			boolean dataRelevant = isDataRelevant(aImportData, arcadActorZoneEO.getLastExternalSystemLog());
			if (!dataRelevant) {
				return;
			}

			boolean isChanged = fillActorZone(aImportData, arcadActorZoneEO, aExternalSystemLogEO);
			if (isChanged) {
				validateUpdate(arcadActorZoneEO, aDataIdent, aImportResultContext, aImportResult);
			}
		}

	}

	private boolean fillActorZone(BCiArcadActorZone aSource, BCcArcadActorZoneEO aTarget, BCcExternalSystemLogEO aExternalSystemLogEO) {
		boolean isChanged = updateValue(aSource.getMetierDr(), aTarget.getBusinessType(), aTarget::setBusinessType, false);
		isChanged = updateValue(aSource.getDateModif(), aTarget.getChangedAt(), aTarget::setChangedAt, isChanged);
		isChanged = updateValue(aSource.getDateSuppr(), aTarget.getValidUntil(), aTarget::setValidUntil, isChanged);

		if (aTarget.getChangedAt() == null) {
			isChanged = updateValue(aTarget.getCreatedAt(), aSource.getDateModif(), aTarget::setChangedAt, isChanged);
		}
		if (isChanged) {
			aTarget.setLastExternalSystemLog(aExternalSystemLogEO);
		}

		return isChanged;
	}

	@Override
	protected Map<String, Function<BCiArcadActorZone, Object>> getMandatoryFieldMap(BCiArcadActorZone aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected Class<? extends BCiArcadActorZone> getExportDataClass() {
		return BCcArcadActorZone.class;
	}

	@Override
	public BCnExternalArcadAssignmentDataType getDataType() {
		return BCnExternalArcadAssignmentDataType.ACTOR_ZONE;
	}

}
