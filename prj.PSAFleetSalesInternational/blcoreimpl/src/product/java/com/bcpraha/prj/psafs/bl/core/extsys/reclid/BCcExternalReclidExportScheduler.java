package com.bcpraha.prj.psafs.bl.core.extsys.reclid;

import java.util.function.Function;

import org.hibernate.LockMode;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalIfdbReclidExportScheduler;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRrdiNumberEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalReclidExportScheduler}
 * </p>
 * <p>
 * Description: External reclid export scheduler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.11.2020 13:07
 */
@Component
@Scope(value = "prototype")
public class BCcExternalReclidExportScheduler extends BCcExternalIfdbReclidExportScheduler implements BCiExternalReclidExportScheduler {

	/**
	 * @param aExternalSystemId external system id
	 * @param aIsDeltaExport is delta export
	 * @param aAdditionalProtocolStateRestriction additional protocol state restriction
	 */
	public BCcExternalReclidExportScheduler(
			BCcDataId aExternalSystemId,
			boolean aIsDeltaExport,
			Function<BCnProtocolState, Boolean> aAdditionalProtocolStateRestriction) {
		super(aExternalSystemId, aIsDeltaExport, aAdditionalProtocolStateRestriction);
	}

	@Override
	protected BCnExternalSystemType getExternalSystemType() {
		return BCnExternalSystemType.RECLID;
	}

	@Override
	public void scheduleCustomerExport(BCcDataId aCustomerId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		customerEO.getCustomerRrdiNumberCollection().stream()
				.map(BCcCustomerRrdiNumberEO::getMarketMandant)
				.distinct()
				.forEach(e -> scheduleCustomerMarketMandantUpdate(customerEO, e));
	}

	private void scheduleCustomerMarketMandantUpdate(
			BCcCustomerEO aCustomerEO,
			BCcMarketMandantEO aMarketMandantEO) {

		boolean exportSupported = isExportSupported(aMarketMandantEO.getMarketMandantId());
		if (!exportSupported) {
			return;
		}

		markCustomerForExport(aCustomerEO, aMarketMandantEO);
	}

	@Override
	protected boolean validateCustomer(BCcCustomerEO aCustomerEO, BCcMarketMandantEO aMarketMandantEO) {

		boolean activeRrdiExist = aCustomerEO.getCustomerRrdiNumberCollection().stream()
				.anyMatch(e -> BCsObjectUtils.objectsEqual(e.getMarketMandant(), aMarketMandantEO) && e.isActive());

		if (!activeRrdiExist) {
			return false;
		}

		return super.validateCustomer(aCustomerEO, aMarketMandantEO);
	}

	@Override
	protected void markCustomerHierarchyForExport(BCcExternalCustomerEO aExternalCustomerEO) {
		boolean isFirstExport = resolveIsFirstExport(aExternalCustomerEO);
		if (!isFirstExport) {
			return;
		}
		super.markCustomerHierarchyForExport(aExternalCustomerEO);
	}

	@Override
	protected void markCustomerDependentEntitiesForExport(BCcExternalCustomerEO aExternalCustomerEO) {
		boolean isFirstExport = resolveIsFirstExport(aExternalCustomerEO);
		if (!isFirstExport) {
			return;
		}
		super.markCustomerDependentEntitiesForExport(aExternalCustomerEO);
	}

	@Override
	protected boolean validateProtocol(BCcExternalProtocolEO aExternalProtocolEO) {

		boolean isProtocolValid = super.validateProtocol(aExternalProtocolEO);
		if (!isProtocolValid) {
			return false;
		}

		BCcProtocolEO protocolEO = aExternalProtocolEO.getProtocol();
		BCcProtocolTypeEO protocolTypeEO = protocolEO.getProtocolBaseCondition().getProtocolType();

		if (!BCnProtocolLevel.NATIONAL.equals(protocolTypeEO.getProtocolLevel())) {
			return false;
		}
		if (!BCnProtocolSalesType.DIRECT.equals(protocolTypeEO.getProtocolSalesType())
				&& !BCnProtocolSalesType.CENTRALIZED.equals(protocolTypeEO.getProtocolSalesType())) {
			return false;
		}

		return true;
	}

	@Override
	protected void markProtocolDependentEntitiesForExport(BCcExternalProtocolEO aExternalProtocolEO) {
		BCcProtocolEO protocolEO = aExternalProtocolEO.getProtocol();
		for (BCcProtocolLeaserEO protocolLeaserEO : protocolEO.getProtocolLeaserCollection()) {
			markProtocolLeaserForExport(protocolLeaserEO);
		}
	}

	@Override
	protected void unmarkProtocolDependentEntitiesForExport(BCcExternalProtocolEO aExternalProtocolEO) {
		BCcProtocolEO protocolEO = aExternalProtocolEO.getProtocol();
		for (BCcProtocolLeaserEO protocolLeaserEO : protocolEO.getProtocolLeaserCollection()) {
			unmarkProtocolLeaserForExport(protocolLeaserEO);
		}
	}

	@Override
	protected void markProtocolLeaserDependentEntitiesForExport(BCcExternalProtocolLeaserEO aExternalProtocolLeaserEO) {
	}

	@Override
	protected void unmarkProtocolLeaserDependentEntitiesForExport(BCcExternalProtocolLeaserEO aExternalProtocolLeaserEO) {
	}
}
