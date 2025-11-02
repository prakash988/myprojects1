package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCiIfdbBonusExcludedCustomerLeaser;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCnIfdbDataType;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusExcludedCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCcExternalIfdbBonusExcludedCustomerLeaserExportProvider}
 * </p>
 * <p>
 * Description: external ifdb bonus excluded customer leaser export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/10/2021 5:03 PM
 */
@Service
public class BCcExternalIfdbBonusExcludedCustomerLeaserExportProvider
		extends BCcExternalIfdbCommonExportProvider<BCiIfdbBonusExcludedCustomerLeaser, BCcExternalBonusExcludedCustomerEO>
		implements BCiExternalIfdbBonusExcludedCustomerLeaserExportProvider {

	@Override
	protected List<BCcDataId> resolveExportedEntityIdList(
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder,
			Boolean aIsExportRequired,
			BCcDataId aLastExportLogId) {

		return Collections.emptyList();
	}

	@Override
	protected BCcExternalBonusExcludedCustomerEO loadExportedData(BCcDataId aDataId) {
		throw new UnsupportedOperationException("Unsuppoted operation");
	}

	@Override
	protected boolean validateExportedEntity(BCcExternalBonusExcludedCustomerEO aDataEO) {
		throw new UnsupportedOperationException("Unsuppoted operation");
	}

	@Override
	protected BCiIfdbBonusExcludedCustomerLeaser convertRecord(
			BCcExternalBonusExcludedCustomerEO aDataEO,
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {
		throw new UnsupportedOperationException("Unsuppoted operation");
	}

	@Override
	protected void processExportedEntity(
			BCcExternalBonusExcludedCustomerEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {
		throw new UnsupportedOperationException("Unsuppoted operation");
	}

	@Override
	protected void rollbackExport(
			BCcExternalBonusExcludedCustomerEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {
		throw new UnsupportedOperationException("Unsuppoted operation");
	}

	@Override
	protected Class<BCiIfdbBonusExcludedCustomerLeaser> getExportDataClass() {
		return BCiIfdbBonusExcludedCustomerLeaser.class;
	}

	@Override
	protected BCnIfdbDataType getDataType() {
		return BCnIfdbDataType.BONUS_EXCLUDED_CUSTOMER_LEASER;
	}
}
