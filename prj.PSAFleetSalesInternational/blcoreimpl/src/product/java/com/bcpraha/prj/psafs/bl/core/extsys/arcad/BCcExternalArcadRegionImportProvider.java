package com.bcpraha.prj.psafs.bl.core.extsys.arcad;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.data.BCcArcadRegion;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.data.BCiArcadRegion;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.data.BCnExternalArcadAssignmentDataType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.arcad.BCiArcadDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcArcadRegionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalArcadRegionImportProvider}
 * </p>
 * <p>
 * Description: External arcad region import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.10.2020 23:23
 */
@Service
public class BCcExternalArcadRegionImportProvider extends BCcExternalArcadCommonAssigmentImportProvider<BCiArcadRegion>
		implements BCiExternalArcadRegionImportProvider {

	private static final Map<String, Function<BCiArcadRegion, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiArcadRegion, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiArcadRegion::getCodePaysGes);
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MANDANT,
				BCiArcadRegion::getCodeMarque);
		map.put(
				BCcgEntityMetadata.ARCAD_REGION_EO.REGION_CODE,
				BCiArcadRegion::getCodeDr);
		map.put(
				BCcgEntityMetadata.ARCAD_REGION_EO.BUSINESS_TYPE,
				BCiArcadRegion::getMetierDr);
		map.put(
				BCcgEntityMetadata.ARCAD_REGION_EO.CREATED_AT,
				BCiArcadRegion::getDateCreat);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected void importData(
			BCcDataId aMarketMandantId,
			BCiArcadRegion aImportData,
			List<String> aDataIdent,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalArcadAssignmentImportResultContext aImportResultContext,
			BCiExternalArcadAssignmentImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiArcadDAO arcadDAO = daoManager.getArcadDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcArcadRegionEO arcadRegionEO = arcadDAO.findArcadRegion(
				aMarketMandantId,
				aImportData.getCodeDr(),
				aImportData.getMetierDr(),
				aImportData.getDateCreat());
		if (arcadRegionEO == null) {
			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

			arcadRegionEO = new BCcArcadRegionEO();
			arcadRegionEO.setMarketMandant(marketMandantEO);
			arcadRegionEO.setRegionCode(aImportData.getCodeDr());
			arcadRegionEO.setBusinessType(aImportData.getMetierDr());
			arcadRegionEO.setCreatedAt(aImportData.getDateCreat());

			fillArcadRegion(aImportData, arcadRegionEO, aExternalSystemLogEO);
			validateAndInsert(arcadRegionEO, aDataIdent, arcadDAO::insertArcadRegion, aImportResultContext, aImportResult);
		}
		else {

			boolean dataRelevant = isDataRelevant(aImportData, arcadRegionEO.getLastExternalSystemLog());
			if (!dataRelevant) {
				return;
			}

			boolean isChanged = fillArcadRegion(aImportData, arcadRegionEO, aExternalSystemLogEO);
			if (isChanged) {
				validateUpdate(arcadRegionEO, aDataIdent, aImportResultContext, aImportResult);
			}
		}
	}

	private boolean fillArcadRegion(BCiArcadRegion aSource, BCcArcadRegionEO aTarget, BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean isChanged = updateValue(aSource.getLibelle(), aTarget.getRegionName(), aTarget::setRegionName, false);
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
	protected Map<String, Function<BCiArcadRegion, Object>> getMandatoryFieldMap(BCiArcadRegion aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected Class<? extends BCiArcadRegion> getExportDataClass() {
		return BCcArcadRegion.class;
	}

	@Override
	public BCnExternalArcadAssignmentDataType getDataType() {
		return BCnExternalArcadAssignmentDataType.REGION;
	}
}
