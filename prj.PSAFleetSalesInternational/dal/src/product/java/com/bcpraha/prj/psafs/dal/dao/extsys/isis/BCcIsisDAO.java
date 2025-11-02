package com.bcpraha.prj.psafs.dal.dao.extsys.isis;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.isis.BCcIsisCoftEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.isis.BCcIsisEfftEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.isis.BCcgIsisCoftEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.isis.BCcgIsisEfftEOMetadata;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcIsisDAO}
 * </p>
 * <p>
 * Description: ISIS dao
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/30/2022 2:53 PM
 */
@Repository
public class BCcIsisDAO extends BCcCommonDAO implements BCiIsisDAO {

	@Override
	public BCcIsisCoftEO findIsisCoft(BCcDataId aMarketMandantId, String aDoNumber, String aVin) {
		BCcgIsisCoftEOMetadata metadata = BCcgIsisCoftEOMetadata.isisCoft;

		HibernateQuery<BCcIsisCoftEO> query = createDetachedQueryFrom(metadata);
		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.doNumber.eq(aDoNumber));
		query.where(metadata.vin.eq(aVin));

		BCcIsisCoftEO isisCoftEO = findUniqueByQuery(query, false);
		return isisCoftEO;
	}

	@Override
	public BCcIsisCoftEO insertIsisCoft(BCcIsisCoftEO aIsisCoftEO) {
		BCcIsisCoftEO isisCoftEO = insertData(aIsisCoftEO, true);
		return isisCoftEO;
	}

	@Override
	public BCcIsisEfftEO findIsisEfft(BCcDataId aMarketMandantId, String aDoNumber, String aVin, String aCeElementCode) {
		BCcgIsisEfftEOMetadata metadata = BCcgIsisEfftEOMetadata.isisEfft;

		HibernateQuery<BCcIsisEfftEO> query = createDetachedQueryFrom(metadata);
		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.doNumber.eq(aDoNumber));
		query.where(metadata.vin.eq(aVin));
		query.where(metadata.ceElementCode.eq(aCeElementCode));

		BCcIsisEfftEO isisEfftEO = findUniqueByQuery(query, false);
		return isisEfftEO;
	}

	@Override
	public BCcIsisEfftEO insertIsisEfft(BCcIsisEfftEO aIsisEfftEO) {
		BCcIsisEfftEO isisEfftEO = insertData(aIsisEfftEO, true);
		return isisEfftEO;
	}

	@Override
	public List<BCcIsisEfftEO> getIsisEfftList(BCcDataId aMarketMandantId, String aOrderNumber, Boolean aIsDeleted) {

		BCcgIsisEfftEOMetadata metadata = BCcgIsisEfftEOMetadata.isisEfft;
		HibernateQuery<BCcIsisEfftEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null || aOrderNumber != null) {
			BCcgIsisCoftEOMetadata isisCoftMetadata = BCcgIsisCoftEOMetadata.isisCoft;
			query.leftJoin(isisCoftMetadata)
					.on(isisCoftMetadata.marketMandant.eq(metadata.marketMandant),
							isisCoftMetadata.doType.eq(metadata.doType),
							isisCoftMetadata.doNumber.eq(metadata.doNumber),
							isisCoftMetadata.vin.eq(metadata.vin));

			if (aMarketMandantId != null) {
				query.where(isisCoftMetadata.marketMandant.marketMandantId.eq(aMarketMandantId));
			}

			if (aOrderNumber != null) {
				query.where(isisCoftMetadata.orNumber.eq(aOrderNumber));
			}
		}

		if (aIsDeleted != null) {
			query.where(metadata.isDeleted.eq(aIsDeleted));
		}

		List<BCcIsisEfftEO> resultList = findAll(query);
		return resultList;
	}
}
