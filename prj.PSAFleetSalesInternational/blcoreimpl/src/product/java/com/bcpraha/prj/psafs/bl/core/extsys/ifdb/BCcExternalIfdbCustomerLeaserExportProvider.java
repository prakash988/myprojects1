package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCcIfdbCustomerLeaser;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCiIfdbCustomerLeaser;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCnIfdbDataType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerLeaserLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalIfdbCustomerLeaserExportProvider}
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
 * @date 09.12.2020 17:46
 */
@Service
public class BCcExternalIfdbCustomerLeaserExportProvider
		extends BCcExternalIfdbCommonExportProvider<BCiIfdbCustomerLeaser, BCcExternalCustomerLeaserEO>
		implements BCiExternalIfdbCustomerLeaserExportProvider {

	@Override
	protected List<BCcDataId> resolveExportedEntityIdList(
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder,
			Boolean aIsExportRequired,
			BCcDataId aLastExportLogId) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<BCcDataId> customerLeaserIdList = customerDAO.getExternalCustomerLeaserIdList(
				aMarketMandantId,
				BCnExternalSystemType.IFDB.getItemCode(),
				aIsExportRequired,
				aLastExportLogId);

		return customerLeaserIdList;
	}

	@Override
	protected BCcExternalCustomerLeaserEO loadExportedData(BCcDataId aDataId) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcExternalCustomerLeaserEO externalCustomerLeaserEO = customerDAO.getExternalCustomerLeaser(aDataId, LockMode.PESSIMISTIC_WRITE);
		return externalCustomerLeaserEO;
	}

	@Override
	protected boolean validateExportedEntity(BCcExternalCustomerLeaserEO aDataEO) {
		return aDataEO.isExportRequired();
	}

	@Override
	protected BCiIfdbCustomerLeaser convertRecord(
			BCcExternalCustomerLeaserEO aDataEO,
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

		BCcCustomerLeaserEO customerLeaserEO = aDataEO.getCustomerLeaser();
		BCcCustomerEO customerEO = customerLeaserEO.getCustomer();
		BCcCustomerEO leaserCustomerEO = customerLeaserEO.getLeaserCustomer();

		String customerCode = resolveCustomerCode(customerEO, marketMandantEO, aExportContextHolder);
		String leaserCustomerCode = resolveCustomerCode(leaserCustomerEO, marketMandantEO, aExportContextHolder);

		BCcDataValidityPeriod period = resolveDataValidityPeriod(
				customerLeaserEO.getValidSince(),
				customerLeaserEO.getValidUntil(),
				customerLeaserEO.isDeleted());

		BCcIfdbCustomerLeaser ifdbCustomerLeaser = new BCcIfdbCustomerLeaser();
		ifdbCustomerLeaser.setCustomerCode(customerCode);
		ifdbCustomerLeaser.setCustomerRelationCode("Customer");
		ifdbCustomerLeaser.setLeaserCustomerCode(leaserCustomerCode);
		ifdbCustomerLeaser.setLeaserCustomerRelationCode("Leaser");
		ifdbCustomerLeaser.setValidSince(period.getValidSince());
		ifdbCustomerLeaser.setValidUntil(customerLeaserEO.isDeleted() ? period.getValidUntil() : null);

		return ifdbCustomerLeaser;
	}

	@Override
	protected void processExportedEntity(
			BCcExternalCustomerLeaserEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		aDataEO.setExportRequired(false);

		BCcExternalCustomerLeaserLogEO externalCustomerLeaserLogEO = new BCcExternalCustomerLeaserLogEO();
		externalCustomerLeaserLogEO.setExternalSystemLog(aExternalSystemLogEO);
		externalCustomerLeaserLogEO.setExternalCustomerLeaser(aDataEO);

		externalCustomerLeaserLogEO = customerDAO.insertExternalCustomerLeaserLog(externalCustomerLeaserLogEO);
		aDataEO.setLastExternalExportLog(externalCustomerLeaserLogEO);
	}

	@Override
	protected void rollbackExport(
			BCcExternalCustomerLeaserEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		revertExternalSystemExportableData(
				aDataEO,
				aExternalSystemLogEO,
				e -> getDaoManager().getCustomerDAO().deleteExternalCustomerLeaserLog(e));

	}

	@Override
	protected Class<BCiIfdbCustomerLeaser> getExportDataClass() {
		return BCiIfdbCustomerLeaser.class;
	}

	@Override
	protected BCnIfdbDataType getDataType() {
		return BCnIfdbDataType.CUSTOMER_LEASER;
	}

}
