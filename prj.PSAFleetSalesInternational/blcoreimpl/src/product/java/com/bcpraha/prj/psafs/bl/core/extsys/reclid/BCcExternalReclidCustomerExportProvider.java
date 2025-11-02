package com.bcpraha.prj.psafs.bl.core.extsys.reclid;

import java.util.List;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.extsys.reclid.data.BCcReclidCustomer;
import com.bcpraha.prj.psafs.bl.core.extsys.reclid.data.BCiReclidCustomer;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRrdiNumberEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcExternalReclidCustomerExportProvider}
 * </p>
 * <p>
 * Description: External reclid customer export provider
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
public class BCcExternalReclidCustomerExportProvider extends BCcExternalReclidCommonExportProvider<BCiReclidCustomer, BCcExternalCustomerEO>
		implements BCiExternalReclidCustomerExportProvider {

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Override
	protected List<BCcDataId> resolveExportedEntityIdList(
			BCcDataId aMarketMandantId,
			BCiExternalReclidExportContextHolder aExportContextHolder,
			Boolean aIsExportRequired,
			BCcDataId aLastExportLogId) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		List<BCcDataId> externalCustomerIdList = customerDAO.getExternalCustomerIdList(
				aMarketMandantId,
				BCnExternalSystemType.RECLID.getItemCode(),
				aIsExportRequired,
				aLastExportLogId);

		return externalCustomerIdList;
	}

	@Override
	protected BCcExternalCustomerEO loadExportedData(BCcDataId aDataId) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcExternalCustomerEO externalCustomerEO = customerDAO.getExternalCustomer(aDataId, LockMode.PESSIMISTIC_WRITE);
		return externalCustomerEO;
	}

	@Override
	protected boolean validateExportedEntity(
			BCcExternalCustomerEO aDataEO) {
		return aDataEO.isExportRequired();
	}

	@Override
	protected BCiReclidCustomer convertRecord(
			BCcExternalCustomerEO aDataEO,
			BCcDataId aMarketMandantId,
			BCiExternalReclidExportContextHolder aExportContextHolder) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcCustomerEO customerEO = aDataEO.getCustomer();

		String rrdiNumber = customerEO.getCustomerRrdiNumberCollection().stream()
				.filter(e -> BCsObjectUtils.objectsEqual(e.getMarketMandant().getMarketMandantId(), aMarketMandantId))
				.filter(BCcCustomerRrdiNumberEO::isActive)
				.map(BCcCustomerRrdiNumberEO::getRrdiNumber).findFirst().orElse(null);

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

		String customerCode = resolveCustomerCode(customerEO, marketMandantEO, aExportContextHolder);

		boolean exported = aExportContextHolder.markCustomerAsExported(customerCode, rrdiNumber);
		if (exported) {
			return null;
		}

		String masterCustomerCode = resolveCustomerCode(customerEO.getMasterCustomer(), marketMandantEO, aExportContextHolder);

		BCcProtocolTypeEO protocolTypeEO = resolveProtocolType(customerEO, aMarketMandantId);

		BCcDataId userId = customerCoreService.resolveCustomerOwner(customerEO.getCustomerId(), marketMandantEO.getMandantId());
		String ownerUserCode = null;
		if (userId != null) {
			BCcUserEO userEO = systemDAO.getUser(userId, LockMode.NONE);
			ownerUserCode = userEO.getUserCode();
		}

		BCcReclidCustomer reclidCustomer = new BCcReclidCustomer();

		reclidCustomer.setCustomerCode(customerCode);
		reclidCustomer.setCustomerLegalName(customerEO.getCustomerLegalName());
		reclidCustomer.setCustomerNationalIdent(customerEO.getCustomerNationalIdent());
		reclidCustomer.setCustomerBusinessTypeCode(resolveCustomerBusinessTypeCode(customerEO));
		reclidCustomer.setMasterCustomerCode(masterCustomerCode);
		reclidCustomer.setRrdiNumber(rrdiNumber);
		reclidCustomer.setMandantCode(resolveMandantCode(aExportContextHolder, null));
		reclidCustomer.setCountryCode(resolveCountryCode(aExportContextHolder, marketMandantEO.getMarketId()));
		reclidCustomer.setOwnerUserCode(ownerUserCode);
		reclidCustomer.setActivityStateCode(resolveActivityStateCode(customerEO.getCustomerType()));
		reclidCustomer.setBuyBackCode(resolveBuyBackCode(protocolTypeEO));
		reclidCustomer.setInvoiceCode(resolveInvoiceCode(protocolTypeEO));

		return reclidCustomer;
	}

	private String resolveActivityStateCode(BCnCustomerType aCustomerType) {
		if (BCnCustomerType.CUSTOMER.equals(aCustomerType) || BCnCustomerType.PROSPECTIVE_CUSTOMER.equals(aCustomerType)) {
			return "Active";
		}
		if (BCnCustomerType.FORMER_CUSTOMER.equals(aCustomerType) || BCnCustomerType.FORMER_PROSPECTIVE_CUSTOMER.equals(aCustomerType)) {
			return "Inactive";
		}
		return null;
	}

	@Override
	protected void processExportedEntity(
			BCcExternalCustomerEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalReclidExportContextHolder aExportContextHolder) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		aDataEO.setExportRequired(false);

		BCcExternalCustomerLogEO externalCustomerLogEO = new BCcExternalCustomerLogEO();
		externalCustomerLogEO.setExternalSystemLog(aExternalSystemLogEO);
		externalCustomerLogEO.setExternalCustomer(aDataEO);

		externalCustomerLogEO = customerDAO.insertExternalCustomerLog(externalCustomerLogEO);
		aDataEO.setLastExternalExportLog(externalCustomerLogEO);

	}

	@Override
	protected void rollbackExport(
			BCcExternalCustomerEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalReclidExportContextHolder aExportContextHolder) {

		revertExternalSystemExportableData(
				aDataEO,
				aExternalSystemLogEO,
				e -> getDaoManager().getCustomerDAO().deleteExternalCustomerLog(e));
	}

	@Override
	protected String resolveExportContextCode() {
		return "CUSTOMER";
	}

	@Override
	protected String resolveExportNameCode() {
		return "ACCOUNT_DIRECT_IFDB";
	}

	@Override
	protected Class<BCiReclidCustomer> getExportDataClass() {
		return BCiReclidCustomer.class;
	}

}
