package com.bcpraha.prj.psafs.bl.core.extsys.cronos;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCcCronosTi1x;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCiCronosTi1x;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCnExternalCronosDataType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.cronos.BCiCronosDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosTi1xEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCronosTi1xProvider}
 * </p>
 * <p>
 * Description: Cronos TI1X provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.02.2021 15:48
 */
@Component
public class BCcExternalCronosTi1xProvider extends BCcExternalCronosCommonImportProvider<BCiCronosTi1x> {

	private static final Map<String, Function<BCiCronosTi1x, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiCronosTi1x, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiCronosTi1x::getMarketCode);
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MANDANT,
				BCiCronosTi1x::getMandantCode);
		map.put(
				BCcgEntityMetadata.CRONOS_TI1X_EO.ID,
				BCiCronosTi1x::getId);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected Map<String, Function<BCiCronosTi1x, Object>> getMandatoryFieldMap(BCiCronosTi1x aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected void importData(
			BCcDataId aMarketMandantId,
			BCiCronosTi1x aImportData,
			List<String> aDataIdent,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalCronosImportResultContext aImportResultContext,
			BCiExternalCronosImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCronosDAO cronosDAO = daoManager.getCronosDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCronosTi1xEO cronosTi1xEO = cronosDAO.findCronosTi1x(aMarketMandantId, aImportData.getId(), aImportData.getOption());
		if (cronosTi1xEO == null) {
			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

			cronosTi1xEO = new BCcCronosTi1xEO();
			cronosTi1xEO.setMarketMandant(marketMandantEO);
			fillData(aImportData, cronosTi1xEO, aExternalSystemLogEO);

			validateAndInsert(cronosTi1xEO, aDataIdent, cronosDAO::insertCronosTi1x, aImportResultContext, aImportResult);
		}
		else if (validateExportDate(cronosTi1xEO.getDateExtraction(), aImportData, aDataIdent, aImportResultContext, aImportResult)) {
			fillData(aImportData, cronosTi1xEO, aExternalSystemLogEO);
			validateUpdate(cronosTi1xEO, aDataIdent, aImportResultContext, aImportResult);
		}

	}

	private boolean fillData(BCiCronosTi1x aSource, BCcCronosTi1xEO aTargetEO, BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean isChanged = updateValue(aSource.getTopAppli(), aTargetEO.getTopAppli(), aTargetEO::setTopAppli, false);
		isChanged = updateValue(aSource.getId(), aTargetEO.getId(), aTargetEO::setId, isChanged);
		isChanged = updateValue(aSource.getVersion(), aTargetEO.getVersion(), aTargetEO::setVersion, isChanged);
		isChanged = updateValue(aSource.getHabExt(), aTargetEO.getHabExt(), aTargetEO::setHabExt, isChanged);
		isChanged = updateValue(aSource.getHabInt(), aTargetEO.getHabInt(), aTargetEO::setHabInt, isChanged);
		isChanged = updateValue(aSource.getOption(), aTargetEO.getOption(), aTargetEO::setOption, isChanged);
		isChanged = updateValue(aSource.getGroupante(), aTargetEO.getGroupante(), aTargetEO::setGroupante, isChanged);
		isChanged = updateValue(aSource.getIndConfid(), aTargetEO.getIndConfid(), aTargetEO::setIndConfid, isChanged);
		isChanged = updateValue(aSource.getIndVisiReseau(), aTargetEO.getIndVisiReseau(), aTargetEO::setIndVisiReseau, isChanged);
		isChanged = updateValue(aSource.getIndGv(), aTargetEO.getIndGv(), aTargetEO::setIndGv, isChanged);
		isChanged = updateValue(aSource.getIndSsl(), aTargetEO.getIndSsl(), aTargetEO::setIndSsl, isChanged);
		isChanged = updateValue(aSource.getIndVpvu(), aTargetEO.getIndVpvu(), aTargetEO::setIndVpvu, isChanged);
		isChanged = updateValue(aSource.getIndEtranger(), aTargetEO.getIndEtranger(), aTargetEO::setIndEtranger, isChanged);
		isChanged = updateValue(aSource.getIndModifReseau(), aTargetEO.getIndModifReseau(), aTargetEO::setIndModifReseau, isChanged);
		isChanged = updateValue(aSource.getIndVisiFlotte(), aTargetEO.getIndVisiFlotte(), aTargetEO::setIndVisiFlotte, isChanged);
		isChanged = updateValue(
				aSource.getStatutTitGroupante(),
				aTargetEO.getStatutTitGroupante(),
				aTargetEO::setStatutTitGroupante,
				isChanged);

		isChanged = updateValue(resolveIsDeletedFlag(aSource), aTargetEO.isDeleted(), aTargetEO::setDeleted, isChanged);

		if (isChanged) {
			aTargetEO.setDateExtraction(aSource.getDateExtraction());
			aTargetEO.setLastExternalSystemLog(aExternalSystemLogEO);
		}
		return isChanged;
	}

	@Override
	public BCnExternalCronosDataType getDataType() {
		return BCnExternalCronosDataType.TI1X;
	}

	@Override
	protected Class<? extends BCcCronosTi1x> getExportDataClass() {
		return BCcCronosTi1x.class;
	}
}
