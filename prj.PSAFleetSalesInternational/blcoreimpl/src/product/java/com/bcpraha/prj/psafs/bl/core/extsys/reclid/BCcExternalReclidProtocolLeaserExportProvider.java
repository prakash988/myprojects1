package com.bcpraha.prj.psafs.bl.core.extsys.reclid;

import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.core.extsys.reclid.data.BCcReclidProtocolLeaser;
import com.bcpraha.prj.psafs.bl.core.extsys.reclid.data.BCiReclidProtocolLeaser;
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
 * Title: {@link BCcExternalReclidProtocolLeaserExportProvider}
 * </p>
 * <p>
 * Description: External reclid leaser export provider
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
public class BCcExternalReclidProtocolLeaserExportProvider
		extends BCcExternalReclidCommonExportProvider<BCiReclidProtocolLeaser, BCcExternalProtocolLeaserEO>
		implements BCiExternalReclidProtocolLeaserExportProvider {

	@Override
	protected List<BCcDataId> resolveExportedEntityIdList(
			BCcDataId aMarketMandantId,
			BCiExternalReclidExportContextHolder aExportContextHolder,
			Boolean aIsExportRequired,
			BCcDataId aLastExportLogId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcDataId> protocolLeaserIdList = protocolDAO.getExternalProtocolLeaserIdList(
				aMarketMandantId,
				BCnExternalSystemType.RECLID.getItemCode(),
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
	protected BCiReclidProtocolLeaser convertRecord(
			BCcExternalProtocolLeaserEO aDataEO,
			BCcDataId aMarketMandantId,
			BCiExternalReclidExportContextHolder aExportContextHolder) {

		BCcProtocolLeaserEO protocolLeaserEO = aDataEO.getProtocolLeaser();
		BCcProtocolEO protocolEO = protocolLeaserEO.getProtocol();

		BCcDataValidityPeriod period = resolveProtocolBasedDataValidityPeriod(
				protocolEO,
				protocolLeaserEO.getEffectiveValidSince(),
				protocolLeaserEO.getEffectiveValidUntil(),
				protocolLeaserEO.isDeleted());

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

		String customerCode = resolveCustomerCode(
				protocolLeaserEO.getCustomerLeaser().getLeaserCustomer(),
				marketMandantEO,
				aExportContextHolder);

		BCcReclidProtocolLeaser reclidProtocolLeaser = new BCcReclidProtocolLeaser();
		reclidProtocolLeaser.setProtocolCode(protocolEO.getProtocolCode());
		reclidProtocolLeaser.setCustomerCode(customerCode);
		reclidProtocolLeaser.setValidSince(period.getValidSince());
		reclidProtocolLeaser.setValidUntil(period.getValidUntil());

		return reclidProtocolLeaser;
	}

	@Override
	protected void processExportedEntity(
			BCcExternalProtocolLeaserEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalReclidExportContextHolder aExportContextHolder) {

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
			BCiExternalReclidExportContextHolder aExportContextHolder) {

		revertExternalSystemExportableData(
				aDataEO,
				aExternalSystemLogEO,
				e -> getDaoManager().getProtocolDAO().deleteExternalProtocolLeaserLog(e));

	}

	@Override
	protected String resolveExportContextCode() {
		return "LEASER";
	}

	@Override
	protected String resolveExportNameCode() {
		return "OPPORTUNITY-DIRECT-LEASER_IFDB";
	}

	@Override
	protected Class<BCiReclidProtocolLeaser> getExportDataClass() {
		return BCiReclidProtocolLeaser.class;
	}

}
