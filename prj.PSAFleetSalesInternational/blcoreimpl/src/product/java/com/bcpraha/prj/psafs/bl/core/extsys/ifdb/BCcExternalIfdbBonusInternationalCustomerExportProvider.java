package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCiIfdbCustomer;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCnIfdbDataType;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCcExternalIfdbBonusInternationalCustomerExportProvider}
 * </p>
 * <p>
 * Description: External ifdb customer export provider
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
public class BCcExternalIfdbBonusInternationalCustomerExportProvider
		extends BCcExternalIfdbCommonExportProvider<BCiIfdbCustomer, BCcExternalCustomerEO>
		implements BCiExternalIfdbBonusInternationalCustomerExportProvider {

	@Override
	protected List<BCcDataId> resolveExportedEntityIdList(
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder,
			Boolean aIsExportRequired,
			BCcDataId aLastExportLogId) {
		return Collections.emptyList();
	}

	@Override
	protected BCcExternalCustomerEO loadExportedData(BCcDataId aDataId) {
		throw new UnsupportedOperationException("Unsuppoted operation");
	}

	@Override
	protected BCiIfdbCustomer convertRecord(
			BCcExternalCustomerEO aDataEO, BCcDataId aMarketMandantId, BCiExternalIfdbExportContextHolder aExportContextHolder) {
		throw new UnsupportedOperationException("Unsuppoted operation");
	}

	@Override
	protected void processExportedEntity(
			BCcExternalCustomerEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {
		throw new UnsupportedOperationException("Unsuppoted operation");
	}

	@Override
	protected void rollbackExport(
			BCcExternalCustomerEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {
		throw new UnsupportedOperationException("Unsuppoted operation");
	}

	@Override
	protected BCnIfdbDataType getDataType() {
		return BCnIfdbDataType.BONUS_INTERNATIONAL_CUSTOMER;
	}

	@Override
	protected Class<BCiIfdbCustomer> getExportDataClass() {
		return BCiIfdbCustomer.class;
	}

}
