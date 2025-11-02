package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCcIfdbProtocolLeaser;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCiIfdbProtocolLeaser;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCnIfdbDataType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolLeaserLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalIfdbProtocolLeaserExportProvider}
 * </p>
 * <p>
 * Description: External ifdb leaser export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.10.2020 15:04
 */
@Service
public class BCcExternalIfdbProtocolLeaserExportProvider
		extends BCcExternalIfdbCommonExportProvider<BCiIfdbProtocolLeaser, BCcExternalProtocolLeaserEO>
		implements BCiExternalIfdbProtocolLeaserExportProvider {

	@Override
	protected List<BCcDataId> resolveExportedEntityIdList(
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder,
			Boolean aIsExportRequired,
			BCcDataId aLastExportLogId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcDataId> protocolLeaserIdList = protocolDAO.getExternalProtocolLeaserIdList(
				aMarketMandantId,
				BCnExternalSystemType.IFDB.getItemCode(),
				aIsExportRequired,
				aLastExportLogId);

		return protocolLeaserIdList;
	}

	@Override
	protected BCcExternalProtocolLeaserEO loadExportedData(BCcDataId aDataId) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcExternalProtocolLeaserEO externalProtocolLeaserEO = protocolDAO.getExternalProtocolLeaser(aDataId, LockMode.PESSIMISTIC_WRITE);
		return externalProtocolLeaserEO;
	}

	@Override
	protected boolean validateExportedEntity(BCcExternalProtocolLeaserEO aDataEO) {
		return aDataEO.isExportRequired();
	}

	@Override
	protected BCiIfdbProtocolLeaser convertRecord(
			BCcExternalProtocolLeaserEO aDataEO,
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

		BCcProtocolLeaserEO protocolLeaserEO = aDataEO.getProtocolLeaser();
		BCcProtocolEO protocolEO = protocolLeaserEO.getProtocol();

		BCcDataValidityPeriod period = resolveProtocolBasedDataValidityPeriod(
				protocolEO,
				protocolLeaserEO.getEffectiveValidSince(),
				protocolLeaserEO.getEffectiveValidUntil(),
				protocolLeaserEO.isDeleted());

		String customerCode = resolveCustomerCode(
				protocolLeaserEO.getCustomerLeaser().getLeaserCustomer(),
				marketMandantEO,
				aExportContextHolder);

		BCcIfdbProtocolLeaser ifdbProtocolLeaser = new BCcIfdbProtocolLeaser();
		ifdbProtocolLeaser.setProtocolCode(protocolEO.getProtocolCode());
		ifdbProtocolLeaser.setCustomerCode(customerCode);
		ifdbProtocolLeaser.setValidSince(period.getValidSince());
		ifdbProtocolLeaser.setValidUntil(period.getValidUntil());

		return ifdbProtocolLeaser;
	}

	@Override
	protected void processExportedEntity(
			BCcExternalProtocolLeaserEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		aDataEO.setExportRequired(false);

		BCcExternalProtocolLeaserLogEO externalProtocolLeaserLogEO = new BCcExternalProtocolLeaserLogEO();
		externalProtocolLeaserLogEO.setExternalSystemLog(aExternalSystemLogEO);
		externalProtocolLeaserLogEO.setExternalProtocolLeaser(aDataEO);

		externalProtocolLeaserLogEO = protocolDAO.insertExternalProtocolLeaserLog(externalProtocolLeaserLogEO);
		aDataEO.setLastExternalExportLog(externalProtocolLeaserLogEO);
	}

	@Override
	protected void rollbackExport(
			BCcExternalProtocolLeaserEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		revertExternalSystemExportableData(
				aDataEO,
				aExternalSystemLogEO,
				e -> getDaoManager().getProtocolDAO().deleteExternalProtocolLeaserLog(e));

	}

	@Override
	protected Class<BCiIfdbProtocolLeaser> getExportDataClass() {
		return BCiIfdbProtocolLeaser.class;
	}

	@Override
	protected BCnIfdbDataType getDataType() {
		return BCnIfdbDataType.PROTOCOL_LEASER;
	}

}
