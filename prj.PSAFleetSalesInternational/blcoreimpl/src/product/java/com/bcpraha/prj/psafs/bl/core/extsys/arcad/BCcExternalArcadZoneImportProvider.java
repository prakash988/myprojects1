package com.bcpraha.prj.psafs.bl.core.extsys.arcad;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.data.BCcArcadZone;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.data.BCiArcadZone;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.data.BCnExternalArcadAssignmentDataType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.arcad.BCiArcadDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcArcadZoneEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalArcadZoneImportProvider}
 * </p>
 * <p>
 * Description: External arcad zone import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.10.2020 14:09
 */
@Service
public class BCcExternalArcadZoneImportProvider extends BCcExternalArcadCommonAssigmentImportProvider<BCiArcadZone>
		implements BCiExternalArcadZoneImportProvider {

	private static final Map<String, Function<BCiArcadZone, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiArcadZone, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiArcadZone::getCodePaysGes);
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MANDANT,
				BCiArcadZone::getCodeMarque);
		map.put(
				BCcgEntityMetadata.ARCAD_ZONE_EO.ZONE_CODE,
				BCiArcadZone::getCodeSecteur);
		map.put(
				BCcgEntityMetadata.ARCAD_ZONE_EO.BUSINESS_TYPE,
				BCiArcadZone::getMetierDr);
		map.put(
				BCcgEntityMetadata.ARCAD_ZONE_EO.CREATED_AT,
				BCiArcadZone::getDateCreat);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected void importData(
			BCcDataId aMarketMandantId,
			BCiArcadZone aImportData,
			List<String> aDataIdent,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalArcadAssignmentImportResultContext aImportResultContext,
			BCiExternalArcadAssignmentImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiArcadDAO arcadDAO = daoManager.getArcadDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcArcadZoneEO arcadZoneEO = arcadDAO.findArcadZone(
				aMarketMandantId,
				aImportData.getCodeSecteur(),
				aImportData.getCodeDr(),
				aImportData.getMetierDr(),
				aImportData.getDateCreat());
		if (arcadZoneEO == null) {
			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

			arcadZoneEO = new BCcArcadZoneEO();
			arcadZoneEO.setMarketMandant(marketMandantEO);
			arcadZoneEO.setZoneCode(aImportData.getCodeSecteur());
			arcadZoneEO.setRegionCode(aImportData.getCodeDr());
			arcadZoneEO.setBusinessType(aImportData.getMetierDr());
			arcadZoneEO.setCreatedAt(aImportData.getDateCreat());

			fillArcadZone(aImportData, arcadZoneEO, aExternalSystemLogEO);
			validateAndInsert(arcadZoneEO, aDataIdent, arcadDAO::insertArcadZone, aImportResultContext, aImportResult);
		}
		else {

			boolean dataRelevant = isDataRelevant(aImportData, arcadZoneEO.getLastExternalSystemLog());
			if (!dataRelevant) {
				return;
			}

			boolean isChanged = fillArcadZone(aImportData, arcadZoneEO, aExternalSystemLogEO);
			if (isChanged) {
				validateUpdate(arcadZoneEO, aDataIdent, aImportResultContext, aImportResult);
			}
		}
	}

	private boolean fillArcadZone(BCiArcadZone aSource, BCcArcadZoneEO aTarget, BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean isChanged = updateValue(aSource.getLibelle(), aTarget.getZoneName(), aTarget::setZoneName, false);
		isChanged = updateValue(aSource.getCodeActeur(), aTarget.getLinkedRrdiNumber(), aTarget::setLinkedRrdiNumber, isChanged);
		isChanged = updateValue(aSource.getIdResponsible(), aTarget.getResponsibleUserIdent(), aTarget::setResponsibleUserIdent, isChanged);
		isChanged = updateValue(aSource.getDateModif(), aTarget.getChangedAt(), aTarget::setChangedAt, isChanged);
		isChanged = updateValue(aSource.getDateSuppr(), aTarget.getValidUntil(), aTarget::setValidUntil, isChanged);

		if (aTarget.getChangedAt() == null) {
			isChanged = updateValue(aSource.getDateModif(), aTarget.getCreatedAt(), aTarget::setChangedAt, isChanged);
		}

		if (isChanged) {
			aTarget.setLastExternalSystemLog(aExternalSystemLogEO);
		}

		return isChanged;
	}

	@Override
	protected Map<String, Function<BCiArcadZone, Object>> getMandatoryFieldMap(BCiArcadZone aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected Class<? extends BCiArcadZone> getExportDataClass() {
		return BCcArcadZone.class;
	}

	@Override
	public BCnExternalArcadAssignmentDataType getDataType() {
		return BCnExternalArcadAssignmentDataType.ZONE;
	}

}
