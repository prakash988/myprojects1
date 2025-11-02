package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import java.util.Date;
import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCcIfdbProtocolPromoCode;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCiIfdbProtocolPromoCode;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCnIfdbDataType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolPromoCodeLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolPromoCodeEO;

/**
 * <p>
 * Title: {@link BCcExternalIfdbProtocolPromoCodeExportProvider}
 * </p>
 * <p>
 * Description: IFdb protocol promo code
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.11.2020 11:07
 */
@Service
public class BCcExternalIfdbProtocolPromoCodeExportProvider
		extends BCcExternalIfdbCommonExportProvider<BCiIfdbProtocolPromoCode, BCcExternalProtocolPromoCodeEO>
		implements BCiExternalIfdbProtocolPromoCodeExportProvider {

	@Override
	protected List<BCcDataId> resolveExportedEntityIdList(
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder,
			Boolean aIsExportRequired,
			BCcDataId aLastExportLogId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcDataId> externalProtocolPromoCodeIdList = protocolDAO.getExternalProtocolPromoCodeIdList(
				aMarketMandantId,
				BCnExternalSystemType.IFDB.getItemCode(),
				aIsExportRequired,
				aLastExportLogId);

		return externalProtocolPromoCodeIdList;
	}

	@Override
	protected BCcExternalProtocolPromoCodeEO loadExportedData(BCcDataId aDataId) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcExternalProtocolPromoCodeEO externalProtocolPromoCodeEO = protocolDAO.getExternalProtocolPromoCode(
				aDataId,
				LockMode.PESSIMISTIC_WRITE);
		return externalProtocolPromoCodeEO;
	}

	@Override
	protected BCiIfdbProtocolPromoCode convertRecord(
			BCcExternalProtocolPromoCodeEO aDataEO,
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCcProtocolPromoCodeEO protocolPromoCodeEO = aDataEO.getProtocolPromoCode();
		BCcProtocolEO protocolEO = protocolPromoCodeEO.getProtocol();
		BCcPromoCodeEO promoCodeEO = protocolPromoCodeEO.getPromoCode();

		Date validSince = BCsCommonUtils.resolveMaxValue(protocolEO.getValidSince(), promoCodeEO.getValidSince());
		Date validUntil = BCsCommonUtils.resolveMinValue(protocolEO.getValidUntil(), promoCodeEO.getValidUntil());

		BCcIfdbProtocolPromoCode ifdbProtocolPromoCode = new BCcIfdbProtocolPromoCode();
		ifdbProtocolPromoCode.setProtocolCode(protocolEO.getProtocolCode());
		ifdbProtocolPromoCode.setPromoCode(promoCodeEO.getPromoCode());
		ifdbProtocolPromoCode.setValidSince(validSince);
		ifdbProtocolPromoCode.setValidUntil(validUntil);

		return ifdbProtocolPromoCode;
	}

	@Override
	protected void processExportedEntity(
			BCcExternalProtocolPromoCodeEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		aDataEO.setExportRequired(false);

		BCcExternalProtocolPromoCodeLogEO externalProtocolPromoCodeLogEO = new BCcExternalProtocolPromoCodeLogEO();
		externalProtocolPromoCodeLogEO.setExternalSystemLog(aExternalSystemLogEO);
		externalProtocolPromoCodeLogEO.setExternalProtocolPromoCode(aDataEO);

		externalProtocolPromoCodeLogEO = protocolDAO.insertExternalProtocolPromoCodeLog(externalProtocolPromoCodeLogEO);
		aDataEO.setLastExternalExportLog(externalProtocolPromoCodeLogEO);

	}

	@Override
	protected void rollbackExport(
			BCcExternalProtocolPromoCodeEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		revertExternalSystemExportableData(
				aDataEO,
				aExternalSystemLogEO,
				e -> getDaoManager().getProtocolDAO().deleteExternalProtocolPromoCodeLog(e));
	}

	@Override
	protected Class<BCiIfdbProtocolPromoCode> getExportDataClass() {
		return BCiIfdbProtocolPromoCode.class;
	}

	@Override
	protected BCnIfdbDataType getDataType() {
		return BCnIfdbDataType.PROTOCOL_PROMO_CODE;
	}
}
