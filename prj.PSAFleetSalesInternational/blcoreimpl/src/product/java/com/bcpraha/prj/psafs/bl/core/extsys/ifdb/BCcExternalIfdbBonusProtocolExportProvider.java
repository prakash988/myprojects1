package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import java.util.List;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCcIfdbBonusProtocol;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCiIfdbBonusProtocol;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCnIfdbDataType;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.bonus.BCiBonusDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusProtocolLogEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcExternalIfdbBonusProtocolExportProvider}
 * </p>
 * <p>
 * Description: external Ifdb bonus protocol export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/11/2021 11:59 AM
 */
@Service
public class BCcExternalIfdbBonusProtocolExportProvider
		extends BCcExternalIfdbCommonExportProvider<BCiIfdbBonusProtocol, BCcExternalBonusProtocolEO>
		implements BCiExternalIfdbBonusProtocolExportProvider {

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Override
	protected List<BCcDataId> resolveExportedEntityIdList(
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder,
			Boolean aIsExportRequired,
			BCcDataId aLastExportLogId) {

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
		List<BCcDataId> bonusIdList = bonusDAO.getExternalBonusProtocolIdList(
				aMarketMandantId,
				BCnExternalSystemType.IFDB.getItemCode(),
				aIsExportRequired,
				aLastExportLogId);

		return bonusIdList;
	}

	@Override
	protected BCcExternalBonusProtocolEO loadExportedData(BCcDataId aDataId) {
		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
		BCcExternalBonusProtocolEO externalBonusProtocolEO = bonusDAO.getExternalBonusProtocol(aDataId, LockMode.PESSIMISTIC_WRITE);
		return externalBonusProtocolEO;
	}

	@Override
	protected boolean validateExportedEntity(BCcExternalBonusProtocolEO aDataEO) {
		return aDataEO.isExportRequired();
	}

	@Override
	protected BCiIfdbBonusProtocol convertRecord(
			BCcExternalBonusProtocolEO aDataEO,
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcBonusProtocolEO bonusProtocolEO = aDataEO.getBonusProtocol();
		BCcBonusEO bonusEO = bonusProtocolEO.getBonus();
		BCcProtocolEO protocolEO = bonusProtocolEO.getProtocol();
		BCcCustomerEO customerEO = protocolEO.getCustomer();

		BCcMarketMandantEO marketMandantEO = bonusEO.getMarketMandant();
		BCcDataId userId = protocolCoreService.resolveProtocolOwner(protocolEO.getProtocolId());
		String ownerUserCode = null;
		if (userId != null) {
			BCcUserEO userEO = systemDAO.getUser(userId, LockMode.NONE);
			ownerUserCode = userEO.getUserCode();
		}

		BCcCurrencyEO currencyEO = marketMandantEO.getMarket().getCurrency();

		String customerCode = resolveCustomerCode(customerEO, marketMandantEO, aExportContextHolder);

		BCcIfdbBonusProtocol ifdbBonusProtocol = new BCcIfdbBonusProtocol();
		ifdbBonusProtocol.setProtocolCode(protocolEO.getProtocolCode());
		ifdbBonusProtocol.setCustomerCode(customerCode);
		ifdbBonusProtocol.setCountry(resolveCountryCode(aExportContextHolder, bonusEO.getMarketId()));
		ifdbBonusProtocol.setProtocolTypeCode(resolveProtocolTypeCode(protocolEO));
		ifdbBonusProtocol.setValidSince(protocolEO.getValidSince());
		ifdbBonusProtocol.setValidUntil(protocolEO.getValidUntil());
		ifdbBonusProtocol.setCurrencyCode(currencyEO.getExternalItemCodeOrDefault());
		ifdbBonusProtocol.setSalesMonitoringCode("Y");
		ifdbBonusProtocol.setOwnerUserCode(ownerUserCode);
		ifdbBonusProtocol.setBonusPsa(false);
		ifdbBonusProtocol.setMandantCode(resolveMandantCode(aExportContextHolder, bonusEO.getMandant().getMandant()));
		ifdbBonusProtocol.setMarketCode(resolveMarketCode(aExportContextHolder, bonusEO.getMarketId()));

		return ifdbBonusProtocol;
	}

	@Override
	protected void processExportedEntity(
			BCcExternalBonusProtocolEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		aDataEO.setExportRequired(false);

		BCcExternalBonusProtocolLogEO externalBonusProtocolLogEO = new BCcExternalBonusProtocolLogEO();
		externalBonusProtocolLogEO.setExternalBonusProtocol(aDataEO);
		externalBonusProtocolLogEO.setExternalSystemLog(aExternalSystemLogEO);

		externalBonusProtocolLogEO = bonusDAO.insertExternalBonusProtocolLog(externalBonusProtocolLogEO);
		aDataEO.setLastExternalExportLog(externalBonusProtocolLogEO);

	}

	@Override
	protected void rollbackExport(
			BCcExternalBonusProtocolEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		revertExternalSystemExportableData(
				aDataEO,
				aExternalSystemLogEO,
				e -> getDaoManager().getBonusDAO().deleteExternalBonusProtocolLog(e));

	}

	@Override
	protected Class<BCiIfdbBonusProtocol> getExportDataClass() {
		return BCiIfdbBonusProtocol.class;
	}

	@Override
	protected BCnIfdbDataType getDataType() {
		return BCnIfdbDataType.BONUS_PROTOCOL;
	}
}
