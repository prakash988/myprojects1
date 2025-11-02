package com.bcpraha.prj.sdbp.dal.dao.extsys;

import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.sdbp.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdbp.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.sdbp.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.sdbp.dal.eo.extsys.BCcgExternalSystemEOMetadata;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcExternalSystemDAO}
 * </p>
 * <p>
 * Description: External system DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.04.2020 17:42
 */
@Repository
public class BCcExternalSystemDAO extends BCcCommonDAO implements BCiExternalSystemDAO {

	@Override
	public BCcExternalSystemEO getExternalSystem(BCcDataId aExternalSystemId) {
		BCcExternalSystemEO externalSystemEO = resolveData(BCcExternalSystemEO.class, aExternalSystemId, LockMode.NONE);
		return externalSystemEO;
	}

	@Override
	public BCcExternalSystemEO findExternalSystem(String aExternalSystemCode) {

		BCcgExternalSystemEOMetadata metadata = BCcgExternalSystemEOMetadata.externalSystem;
		HibernateQuery<BCcExternalSystemEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.externalSystemCode.eq(aExternalSystemCode));

		BCcExternalSystemEO externalSystemEO = findUniqueByQuery(query, true);
		return externalSystemEO;
	}

	@Override
	public BCcExternalSystemEO getExternalSystem(BCnExternalSystemType aExternalSystemType) {

		BCcgExternalSystemEOMetadata metadata = BCcgExternalSystemEOMetadata.externalSystem;
		HibernateQuery<BCcExternalSystemEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.externalSystemCode.eq(aExternalSystemType.getItemCode()));

		BCcExternalSystemEO externalSystemEO = findUniqueByQuery(query, true);
		return externalSystemEO;
	}

	@Override
	public BCcExternalSystemLogEO getExternalSystemLog(BCcDataId aExternalSystemLogId, LockMode aLockMode) {
		BCcExternalSystemLogEO extsysLogEO = resolveData(BCcExternalSystemLogEO.class, aExternalSystemLogId, aLockMode);
		return extsysLogEO;
	}

	@Override
	public BCcExternalSystemLogEO insertExternalSystemLog(BCcExternalSystemLogEO aExternalSystemLogEO) {
		return insertData(aExternalSystemLogEO, true);
	}

}
