package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCcIfdbProtocolDealerAccess;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCiIfdbProtocolDealerAccess;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCnIfdbDataType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolDealerAccessEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolDealerAccessLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolDealerAccessEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalIfdbProtocolDealerAccessExportProvider}
 * </p>
 * <p>
 * Description: External ifdb protocol dealer access export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.11.2020 10:34
 */
@Service
public class BCcExternalIfdbProtocolDealerAccessExportProvider
		extends BCcExternalIfdbCommonExportProvider<BCiIfdbProtocolDealerAccess, BCcExternalProtocolDealerAccessEO>
		implements BCiExternalIfdbProtocolDealerAccessExportProvider {

	@Override
	protected List<BCcDataId> resolveExportedEntityIdList(
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder,
			Boolean aIsExportRequired,
			BCcDataId aLastExportLogId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcDataId> externalProtocolDealerAccessIdList = protocolDAO.getExternalProtocolDealerAccessIdList(
				aMarketMandantId,
				BCnExternalSystemType.IFDB.getItemCode(),
				aIsExportRequired,
				aLastExportLogId);

		return externalProtocolDealerAccessIdList;
	}

	@Override
	protected BCcExternalProtocolDealerAccessEO loadExportedData(BCcDataId aDataId) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcExternalProtocolDealerAccessEO externalProtocolDealerAccessEO = protocolDAO.getExternalProtocolDealerAccess(
				aDataId,
				LockMode.PESSIMISTIC_WRITE);
		return externalProtocolDealerAccessEO;
	}

	@Override
	protected BCiIfdbProtocolDealerAccess convertRecord(
			BCcExternalProtocolDealerAccessEO aDataEO, BCcDataId aMarketMandantId, BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCcProtocolDealerAccessEO protocolDealerAccessEO = aDataEO.getProtocolDealerAccess();
		BCcProtocolEO protocolEO = protocolDealerAccessEO.getProtocol();
		BCcDealerEO dealerEO = protocolDealerAccessEO.getDealer();
		BCcMarketMandantEO marketMandantEO = dealerEO.getMarketMandant();

		BCcDataValidityPeriod period = resolveProtocolBasedDataValidityPeriod(
				protocolEO,
				protocolDealerAccessEO.getEffectiveValidSince(),
				protocolDealerAccessEO.getEffectiveValidUntil(),
				protocolDealerAccessEO.isDeleted());

		BCcIfdbProtocolDealerAccess ifdbProtocolDealerAccess = new BCcIfdbProtocolDealerAccess();
		ifdbProtocolDealerAccess.setProtocolCode(protocolEO.getProtocolCode());
		ifdbProtocolDealerAccess.setRrdiNumber(dealerEO.getRrdiNumber());
		ifdbProtocolDealerAccess.setFrrBrsNumber(dealerEO.getFrrBrsNumber());
		ifdbProtocolDealerAccess.setMandantCode(resolveMandantCode(aExportContextHolder, marketMandantEO.getMandant().getMandant()));
		ifdbProtocolDealerAccess.setCountryCode(resolveCountryCode(aExportContextHolder, marketMandantEO.getMarketId()));
		ifdbProtocolDealerAccess.setValidSince(period.getValidSince());
		ifdbProtocolDealerAccess.setValidUntil(period.getValidUntil());
		ifdbProtocolDealerAccess.setComment(null);

		return ifdbProtocolDealerAccess;
	}

	@Override
	protected void processExportedEntity(
			BCcExternalProtocolDealerAccessEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		aDataEO.setExportRequired(false);

		BCcExternalProtocolDealerAccessLogEO externalProtocolDealerAccessLogEO = new BCcExternalProtocolDealerAccessLogEO();
		externalProtocolDealerAccessLogEO.setExternalSystemLog(aExternalSystemLogEO);
		externalProtocolDealerAccessLogEO.setExternalProtocolDealerAccess(aDataEO);

		externalProtocolDealerAccessLogEO = protocolDAO.insertExternalProtocolDealerAccessLog(externalProtocolDealerAccessLogEO);
		aDataEO.setLastExternalExportLog(externalProtocolDealerAccessLogEO);

	}

	@Override
	protected void rollbackExport(
			BCcExternalProtocolDealerAccessEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		revertExternalSystemExportableData(
				aDataEO,
				aExternalSystemLogEO,
				e -> getDaoManager().getProtocolDAO().deleteExternalProtocolDealerAccessLog(e));

	}

	@Override
	protected Class<BCiIfdbProtocolDealerAccess> getExportDataClass() {
		return BCiIfdbProtocolDealerAccess.class;
	}

	@Override
	protected BCnIfdbDataType getDataType() {
		return BCnIfdbDataType.PROTOCOL_DEALER_ACCESS;
	}
}
