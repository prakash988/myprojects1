package com.bcpraha.prj.psafs.bl.core.extsys.isis;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.isis.data.BCcIsisEfft;
import com.bcpraha.prj.psafs.bl.core.extsys.isis.data.BCiIsisEfft;
import com.bcpraha.prj.psafs.bl.core.extsys.isis.data.BCnExternalIsisDataType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.isis.BCiIsisDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.isis.BCcIsisEfftEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalIsisEfftProvider}
 * </p>
 * <p>
 * Description: isis efft provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/9/2022 10:51 AM
 */
@Component
public class BCcExternalIsisEfftProvider extends BCcExternalIsisCommonImportProvider<BCiIsisEfft> {

	private static final Map<String, Function<BCiIsisEfft, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiIsisEfft, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiIsisEfft::getMarketCode);
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MANDANT,
				BCiIsisEfft::getMandantCode);
		map.put(
				BCcgEntityMetadata.ISIS_EFFT_EO.DO_NUMBER,
				BCiIsisEfft::getDoNumber);
		map.put(
				BCcgEntityMetadata.ISIS_EFFT_EO.VIN,
				BCiIsisEfft::getVin);
		map.put(
				BCcgEntityMetadata.ISIS_EFFT_EO.CE_ELEMENT_CODE,
				BCiIsisEfft::getCeElementCode);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected Map<String, Function<BCiIsisEfft, Object>> getMandatoryFieldMap(BCiIsisEfft aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected void importData(
			BCcDataId aMarketMandantId,
			BCiIsisEfft aImportData,
			List<String> aDataIdent,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIsisImportResultContext aImportResultContext,
			BCiExternalIsisImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiIsisDAO isisDAO = daoManager.getIsisDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcIsisEfftEO isisEfftEO = isisDAO.findIsisEfft(
				aMarketMandantId,
				aImportData.getDoNumber(),
				aImportData.getVin(),
				aImportData.getCeElementCode());
		if (isisEfftEO == null) {
			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

			isisEfftEO = new BCcIsisEfftEO();
			isisEfftEO.setMarketMandant(marketMandantEO);
			fillData(aImportData, isisEfftEO, aExternalSystemLogEO);

			validateAndInsert(isisEfftEO, aDataIdent, isisDAO::insertIsisEfft, aImportResultContext, aImportResult);
		}
		else {
			fillData(aImportData, isisEfftEO, aExternalSystemLogEO);
			validateUpdate(isisEfftEO, aDataIdent, aImportResultContext, aImportResult);
		}

	}

	private boolean fillData(BCiIsisEfft aSource, BCcIsisEfftEO aTargetEO, BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean isChanged = updateValue(aSource.getIndAppli(), aTargetEO.getIndAppli(), aTargetEO::setIndAppli, false);
		isChanged = updateValue(aSource.getDoType(), aTargetEO.getDoType(), aTargetEO::setDoType, isChanged);
		isChanged = updateValue(aSource.getDoNumber(), aTargetEO.getDoNumber(), aTargetEO::setDoNumber, isChanged);
		isChanged = updateValue(aSource.getVin(), aTargetEO.getVin(), aTargetEO::setVin, isChanged);
		isChanged = updateValue(aSource.getCeElementCode(), aTargetEO.getCeElementCode(), aTargetEO::setCeElementCode, isChanged);
		isChanged = updateValue(aSource.getCeElementType(), aTargetEO.getCeElementType(), aTargetEO::setCeElementType, isChanged);
		isChanged = updateValue(aSource.getCeElementTypeDet(), aTargetEO.getCeElementTypeDet(), aTargetEO::setCeElementTypeDet, isChanged);
		isChanged = updateValue(aSource.getCeBtCatalogAmount(), aTargetEO.getCeBtCatalogAmount(), aTargetEO::setCeBtCatalogAmount, isChanged);
		isChanged = updateValue(aSource.getCeBtAmount(), aTargetEO.getCeBtAmount(), aTargetEO::setCeBtAmount, isChanged);
		isChanged = updateValue(
				aSource.getCeDiscountPercentage(),
				aTargetEO.getCeDiscountPercentage(),
				aTargetEO::setCeDiscountPercentage,
				isChanged);
		isChanged = updateValue(aSource.getCeDiscountAmount(), aTargetEO.getCeDiscountAmount(), aTargetEO::setCeDiscountAmount, isChanged);

		if (isChanged) {
			aTargetEO.setLastExternalSystemLog(aExternalSystemLogEO);
		}
		return isChanged;
	}

	@Override
	public BCnExternalIsisDataType getDataType() {
		return BCnExternalIsisDataType.EFFT;
	}

	@Override
	protected Class<? extends BCiIsisEfft> getExportDataClass() {
		return BCcIsisEfft.class;
	}
}
