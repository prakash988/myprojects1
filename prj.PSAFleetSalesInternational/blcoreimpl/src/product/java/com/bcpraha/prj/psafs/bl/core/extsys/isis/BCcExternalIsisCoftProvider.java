package com.bcpraha.prj.psafs.bl.core.extsys.isis;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.isis.data.BCcIsisCoft;
import com.bcpraha.prj.psafs.bl.core.extsys.isis.data.BCiIsisCoft;
import com.bcpraha.prj.psafs.bl.core.extsys.isis.data.BCnExternalIsisDataType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.isis.BCiIsisDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.isis.BCcIsisCoftEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalIsisCoftProvider}
 * </p>
 * <p>
 * Description: isis coft provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/9/2022 10:52 AM
 */
@Component
public class BCcExternalIsisCoftProvider extends BCcExternalIsisCommonImportProvider<BCiIsisCoft> {

	private static final Map<String, Function<BCiIsisCoft, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiIsisCoft, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiIsisCoft::getMarketCode);
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MANDANT,
				BCiIsisCoft::getMandantCode);
		map.put(
				BCcgEntityMetadata.ISIS_COFT_EO.DO_NUMBER,
				BCiIsisCoft::getDoNumber);
		map.put(
				BCcgEntityMetadata.ISIS_COFT_EO.VIN,
				BCiIsisCoft::getVin);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected Map<String, Function<BCiIsisCoft, Object>> getMandatoryFieldMap(BCiIsisCoft aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected void importData(
			BCcDataId aMarketMandantId,
			BCiIsisCoft aImportData,
			List<String> aDataIdent,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIsisImportResultContext aImportResultContext,
			BCiExternalIsisImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiIsisDAO isisDAO = daoManager.getIsisDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcIsisCoftEO isisCoftEO = isisDAO.findIsisCoft(aMarketMandantId, aImportData.getDoNumber(), aImportData.getVin());
		if (isisCoftEO == null) {
			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

			isisCoftEO = new BCcIsisCoftEO();
			isisCoftEO.setMarketMandant(marketMandantEO);
			fillData(aImportData, isisCoftEO, aExternalSystemLogEO);

			validateAndInsert(isisCoftEO, aDataIdent, isisDAO::insertIsisCoft, aImportResultContext, aImportResult);
		}
		else {
			fillData(aImportData, isisCoftEO, aExternalSystemLogEO);
			validateUpdate(isisCoftEO, aDataIdent, aImportResultContext, aImportResult);
		}

	}

	private boolean fillData(BCiIsisCoft aSource, BCcIsisCoftEO aTargetEO, BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean isChanged = updateValue(aSource.getIndAppli(), aTargetEO.getIndiAppli(), aTargetEO::setIndiAppli, false);
		isChanged = updateValue(aSource.getDoType(), aTargetEO.getDoType(), aTargetEO::setDoType, isChanged);
		isChanged = updateValue(aSource.getDoNumber(), aTargetEO.getDoNumber(), aTargetEO::setDoNumber, isChanged);
		isChanged = updateValue(aSource.getVin(), aTargetEO.getVin(), aTargetEO::setVin, isChanged);
		isChanged = updateValue(aSource.getOrNumber(), aTargetEO.getOrNumber(), aTargetEO::setOrNumber, isChanged);
		isChanged = updateValue(aSource.getOrCustomerCode(), aTargetEO.getOrCustomerCode(), aTargetEO::setOrCustomerCode, isChanged);

		if (isChanged) {
			aTargetEO.setLastExternalSystemLog(aExternalSystemLogEO);
		}
		return isChanged;
	}

	@Override
	public BCnExternalIsisDataType getDataType() {
		return BCnExternalIsisDataType.COFT;
	}

	@Override
	protected Class<? extends BCiIsisCoft> getExportDataClass() {
		return BCcIsisCoft.class;
	}
}
