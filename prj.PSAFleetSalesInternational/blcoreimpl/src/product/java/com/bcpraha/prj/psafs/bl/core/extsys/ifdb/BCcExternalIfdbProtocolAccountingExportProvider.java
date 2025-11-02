package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCcIfdbProtocolAccountingDefinition;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCiIfdbProtocolAccountingDefinition;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCnIfdbDataType;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAccountingDefinitionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcSubSubChannelEO;

/**
 * <p>
 * Title: {@link BCcExternalIfdbProtocolAccountingExportProvider}
 * </p>
 * <p>
 * Description: IFDB protocol accounting export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.05.2023 12:24
 */
@Service
public class BCcExternalIfdbProtocolAccountingExportProvider
		extends BCcExternalIfdbCommonExportProvider<BCiIfdbProtocolAccountingDefinition, BCcProtocolAccountingDefinitionEO>
		implements BCiExternalIfdbProtocolAccountingExportProvider {
	@Override
	protected List<BCcDataId> resolveExportedEntityIdList(
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder,
			Boolean aIsExportRequired,
			BCcDataId aLastExportLogId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcDataId> protocolAccountingDefinitionIdList = protocolDAO.getProtocolAccountingDefinitionIdList(aMarketMandantId);
		return protocolAccountingDefinitionIdList;
	}

	@Override
	protected BCcProtocolAccountingDefinitionEO loadExportedData(BCcDataId aDataId) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolAccountingDefinitionEO protocolAccountingDefinitionEO = protocolDAO.getProtocolAccountingDefinition(aDataId, LockMode.NONE);
		return protocolAccountingDefinitionEO;
	}

	@Override
	protected BCiIfdbProtocolAccountingDefinition convertRecord(
			BCcProtocolAccountingDefinitionEO aDataEO,
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCcPromoCodeEO promoCodeEO = aDataEO.getPromoCode();
		BCcSubSubChannelEO subSubChannelEO = aDataEO.getSubSubChannel();

		BCcIfdbProtocolAccountingDefinition ifdbProtocolAccountingDefinition = new BCcIfdbProtocolAccountingDefinition();
		ifdbProtocolAccountingDefinition.setMandantCode(resolveMandantCode(aExportContextHolder, promoCodeEO.getMandant().getMandant()));
		ifdbProtocolAccountingDefinition.setMarketCode(resolveMarketCode(aExportContextHolder, promoCodeEO.getMarketId()));
		ifdbProtocolAccountingDefinition.setPromoCode(promoCodeEO.getPromoCode());
		ifdbProtocolAccountingDefinition.setSubSubChannelName(subSubChannelEO.getSubSubChannelName());
		ifdbProtocolAccountingDefinition.setOpeCode(aDataEO.getOpeCode());
		ifdbProtocolAccountingDefinition.setEotpCode(aDataEO.getEotpCode());
		ifdbProtocolAccountingDefinition.setValidSince(aDataEO.getValidSince());
		ifdbProtocolAccountingDefinition.setValidUntil(aDataEO.getValidUntil());

		return ifdbProtocolAccountingDefinition;
	}

	@Override
	protected void processExportedEntity(
			BCcProtocolAccountingDefinitionEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

	}

	@Override
	public void performRollback(BCiExternalIfdbExportContextHolder aExportContextHolder) {
	}

	@Override
	protected void rollbackExport(
			BCcProtocolAccountingDefinitionEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {
		throw new UnsupportedOperationException();
	}

	@Override
	protected Class<BCiIfdbProtocolAccountingDefinition> getExportDataClass() {
		return BCiIfdbProtocolAccountingDefinition.class;
	}

	@Override
	protected BCnIfdbDataType getDataType() {
		return BCnIfdbDataType.PROTOCOL_ACCOUNTING_DEFINITION;
	}
}
