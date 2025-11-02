package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCiIfdbFleetCode;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCnIfdbDataType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCcExternalIfdbFleetCodeExportProvider}
 * </p>
 * <p>
 * Description: Ifdb fleet code export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.10.2020 22:21
 */
@Service
public class BCcExternalIfdbFleetCodeExportProvider extends BCcExternalIfdbCommonExportProvider<BCiIfdbFleetCode, BCcCommonPersistentEO>
		implements BCiExternalIfdbFleetCodeExportProvider {

	@Override
	protected List<BCcDataId> resolveExportedEntityIdList(
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder,
			Boolean aIsExportRequired,
			BCcDataId aLastExportLogId) {
		return Collections.emptyList();
	}

	@Override
	protected BCcCommonPersistentEO loadExportedData(BCcDataId aDataId) {
		throw new UnsupportedOperationException("Unsuppoted operation");
	}

	@Override
	protected BCiIfdbFleetCode convertRecord(
			BCcCommonPersistentEO aDataEO,
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {
		throw new UnsupportedOperationException("Unsuppoted operation");
	}

	@Override
	protected void processExportedEntity(
			BCcCommonPersistentEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {
		throw new UnsupportedOperationException("Unsuppoted operation");
	}

	@Override
	protected void rollbackExport(
			BCcCommonPersistentEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {
		throw new UnsupportedOperationException("Unsuppoted operation");
	}

	@Override
	protected BCnIfdbDataType getDataType() {
		return BCnIfdbDataType.FLEET_CODE;
	}

	@Override
	protected Class<BCiIfdbFleetCode> getExportDataClass() {
		return BCiIfdbFleetCode.class;
	}

}
