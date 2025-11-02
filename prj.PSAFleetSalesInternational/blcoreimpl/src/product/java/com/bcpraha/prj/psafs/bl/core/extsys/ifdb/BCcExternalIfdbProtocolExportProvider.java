package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import java.util.List;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCcIfdbProtocol;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCiIfdbProtocol;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCnIfdbDataType;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcExternalIfdbProtocolExportProvider}
 * </p>
 * <p>
 * Description: External ifdb protocol export provider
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
public class BCcExternalIfdbProtocolExportProvider extends BCcExternalIfdbCommonExportProvider<BCiIfdbProtocol, BCcExternalProtocolEO>
		implements BCiExternalIfdbProtocolExportProvider {

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Override
	protected List<BCcDataId> resolveExportedEntityIdList(
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder,
			Boolean aIsExportRequired,
			BCcDataId aLastExportLogId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcDataId> protocolIdList = protocolDAO.getExternalProtocolIdList(
				aMarketMandantId,
				BCnExternalSystemType.IFDB.getItemCode(),
				aIsExportRequired,
				aLastExportLogId);

		return protocolIdList;
	}

	@Override
	protected BCcExternalProtocolEO loadExportedData(BCcDataId aDataId) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcExternalProtocolEO externalProtocolEO = protocolDAO.getExternalProtocol(aDataId, LockMode.PESSIMISTIC_WRITE);
		return externalProtocolEO;
	}

	@Override
	protected boolean validateExportedEntity(BCcExternalProtocolEO aDataEO) {
		return aDataEO.isExportRequired();
	}

	@Override
	protected BCiIfdbProtocol convertRecord(
			BCcExternalProtocolEO aDataEO,
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcProtocolEO protocolEO = aDataEO.getProtocol();
		BCcCustomerEO customerEO = protocolEO.getCustomer();
		BCcProtocolTypeEO protocolTypeEO = protocolEO.getProtocolBaseCondition().getProtocolType();

		BCcMarketMandantEO marketMandantEO = protocolTypeEO.getMarketMandant();
		BCcDataId userId = protocolCoreService.resolveProtocolOwner(protocolEO.getProtocolId());
		String ownerUserCode = null;
		if (userId != null) {
			BCcUserEO userEO = systemDAO.getUser(userId, LockMode.NONE);
			ownerUserCode = userEO.getUserCode();
		}

		BCcCurrencyEO currencyEO = marketMandantEO.getMarket().getCurrency();

		String customerCode = resolveCustomerCode(customerEO, marketMandantEO, aExportContextHolder);

		BCcDataValidityPeriod protocolValidityPeriod = resolveProtocolBasedDataValidityPeriod(
				protocolEO,
				protocolEO.getValidSince(),
				protocolEO.getValidUntil(),
				false);

		BCcIfdbProtocol ifdbProtocol = new BCcIfdbProtocol();
		ifdbProtocol.setProtocolCode(protocolEO.getProtocolCode());
		ifdbProtocol.setCustomerCode(customerCode);
		ifdbProtocol.setCountryCode(resolveCountryCode(aExportContextHolder, protocolTypeEO.getMarketId()));
		ifdbProtocol.setProtocolTypeCode(resolveProtocolTypeCode(protocolEO));
		ifdbProtocol.setValidSince(protocolValidityPeriod.getValidSince());
		ifdbProtocol.setValidUntil(protocolValidityPeriod.getValidUntil());
		ifdbProtocol.setCurrencyCode(currencyEO.getExternalItemCodeOrDefault());
		ifdbProtocol.setMasterProtocolCode(null);
		ifdbProtocol.setSalesMonitoringCode("N");
		ifdbProtocol.setMandantCode(resolveMandantCode(aExportContextHolder, protocolTypeEO.getMandant().getMandant()));
		ifdbProtocol.setInvoiceCode(resolveInvoiceCode(protocolTypeEO));
		ifdbProtocol.setOwnerUserCode(ownerUserCode);
		/* HPTASK simon.kohout 23.11.2020 11:30 discount? */
		ifdbProtocol.setDiscount(null);
		ifdbProtocol.setFinancialDescription(null);
		ifdbProtocol.setSubsidingFinancialRate(null);
		ifdbProtocol.setServicesDiscount(null);

		return ifdbProtocol;
	}

	@Override
	protected void processExportedEntity(
			BCcExternalProtocolEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		aDataEO.setExportRequired(false);

		BCcExternalProtocolLogEO externalProtocolLogEO = new BCcExternalProtocolLogEO();
		externalProtocolLogEO.setExternalProtocol(aDataEO);
		externalProtocolLogEO.setExternalSystemLog(aExternalSystemLogEO);

		externalProtocolLogEO = protocolDAO.insertExternalProtocolLog(externalProtocolLogEO);
		aDataEO.setLastExternalExportLog(externalProtocolLogEO);

	}

	@Override
	protected void rollbackExport(
			BCcExternalProtocolEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		revertExternalSystemExportableData(
				aDataEO,
				aExternalSystemLogEO,
				e -> getDaoManager().getProtocolDAO().deleteExternalProtocolLog(e));

	}

	@Override
	protected Class<BCiIfdbProtocol> getExportDataClass() {
		return BCiIfdbProtocol.class;
	}

	@Override
	protected BCnIfdbDataType getDataType() {
		return BCnIfdbDataType.PROTOCOL;
	}
}
