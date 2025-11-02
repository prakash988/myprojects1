package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import java.util.List;
import java.util.function.Function;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRelationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalIfdbInitExportScheduler}
 * </p>
 * <p>
 * Description: External ifdb init export scheduler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.10.2022 15:03
 */
@Component
@Scope(value = "prototype")
public class BCcExternalIfdbInitExportScheduler extends BCcExternalIfdbExportScheduler {

	private final boolean includeHistoricCustomerRelations;
	private final boolean forceCustomerExportForAllMandants;

	/**
	 * @param aExternalSystemId external system id
	 * @param aAdditionalProtocolStateRestriction additional protocol state restriction
	 * @param aForceCustomerExportForAllMandants strict mandant separation
	 * @param aIncludeHistoricCustomerRelations include historic customer relations
	 */
	public BCcExternalIfdbInitExportScheduler(
			BCcDataId aExternalSystemId,
			Function<BCnProtocolState, Boolean> aAdditionalProtocolStateRestriction,
			boolean aForceCustomerExportForAllMandants,
			boolean aIncludeHistoricCustomerRelations) {
		super(aExternalSystemId, false, aAdditionalProtocolStateRestriction);
		includeHistoricCustomerRelations = aIncludeHistoricCustomerRelations;
		forceCustomerExportForAllMandants = aForceCustomerExportForAllMandants;
	}

	@Override
	protected boolean resolveMarkCustomerForExportInAllMandants() {
		return forceCustomerExportForAllMandants;
	}

	@Override
	protected boolean isCustomerHierarchyRelevant(BCcExternalCustomerEO aExternalCustomerEO) {

		if (!this.includeHistoricCustomerRelations) {
			return super.isCustomerHierarchyRelevant(aExternalCustomerEO);
		}

		BCcCustomerEO customerEO = aExternalCustomerEO.getCustomer();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<BCcCustomerRelationEO> customerRelationList = customerDAO.getCustomerRelationList(
				null,
				null,
				null,
				customerEO.getCustomerId(),
				null,
				BCsDateTimeUtils.createCurrentDate(),
				null);

		boolean relevantMasterCustomerExist = customerRelationList.stream().anyMatch(e -> {
			BCcExternalCustomerEO masterExternalCustomerEO = findOrCreateExternalCustomer(
					e.getMasterCustomer(),
					aExternalCustomerEO.getMarketMandant());
			return masterExternalCustomerEO.isExportRequired() || !resolveIsFirstExport(masterExternalCustomerEO);
		});

		return relevantMasterCustomerExist;
	}

	@Override
	protected void markCustomerHierarchyForExport(BCcExternalCustomerEO aExternalCustomerEO) {

		if (!this.includeHistoricCustomerRelations) {
			super.markCustomerHierarchyForExport(aExternalCustomerEO);
			return;
		}

		BCcCustomerEO customerEO = aExternalCustomerEO.getCustomer();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<BCcCustomerRelationEO> customerRelationList = customerDAO.getCustomerRelationList(
				null,
				customerEO.getCustomerId(),
				null, null,
				null,
				BCsDateTimeUtils.createCurrentDate(),
				null);

		for (BCcCustomerRelationEO customerRelationEO : customerRelationList) {
			markCustomerForExport(customerRelationEO.getSlaveCustomer(), aExternalCustomerEO.getMarketMandant());
		}
	}

	@Override
	protected void unMarkCustomerHierarchy(BCcCustomerEO aCustomerEO, BCcMarketMandantEO aMarketMandantEO) {

		if (!this.includeHistoricCustomerRelations) {
			super.unMarkCustomerHierarchy(aCustomerEO, aMarketMandantEO);
			return;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<BCcCustomerRelationEO> customerRelationList = customerDAO.getCustomerRelationList(
				null,
				aCustomerEO.getCustomerId(),
				null, null,
				null,
				BCsDateTimeUtils.createCurrentDate(),
				null);

		for (BCcCustomerRelationEO customerRelationEO : customerRelationList) {
			unmarkCustomerForExport(customerRelationEO.getSlaveCustomer(), aMarketMandantEO, false);
		}
	}
}
