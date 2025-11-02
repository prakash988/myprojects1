package com.bcpraha.prj.psafs.dal.dao.car;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.hibernate.BCsQueryDslDaoUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBrandConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBrandEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarSegmentConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarSegmentDescriptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarBrandConfigurationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarBrandEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarSegmentConfigurationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarSegmentEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarBrandEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarBrandEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerCarPoolEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolRequestCarPoolEOMetadata;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCarDAO}
 * </p>
 * <p>
 * Description: Car DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.12.2020 13:20
 */
@Repository
public class BCcCarDAO extends BCcCommonDAO implements BCiCarDAO {

	/* Car brand */

	@Override
	public BCcCarBrandEO getCarBrand(BCcDataId aCarBrandId, LockMode aLockMode) {
		BCcCarBrandEO carBrandEO = resolveData(BCcCarBrandEO.class, aCarBrandId, aLockMode);
		return carBrandEO;
	}

	@Override
	public BCcCarBrandEO findCarBrand(String aCarBrandCode) {
		BCcgCarBrandEOMetadata metadata = BCcgCarBrandEOMetadata.carBrand;
		HibernateQuery<BCcCarBrandEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.carBrandCode.eq(aCarBrandCode));

		BCcCarBrandEO carBrandEO = findUniqueByQuery(query, false);

		return carBrandEO;
	}

	@Override
	public BCcCarBrandEO insertCarBrand(BCcCarBrandEO aCarBrandEO) {
		BCcCarBrandEO carBrandEO = insertData(aCarBrandEO, true);
		return carBrandEO;
	}

	@Override
	public void deleteCarBrand(BCcCarBrandEO aCarBrandEO) {
		BCcgProtocolRequestCarPoolEOMetadata protocolRequestCarPoolMetadata = BCcgProtocolRequestCarPoolEOMetadata.protocolRequestCarPool;
		BCsQueryDslDaoUtils.processReferencedData(
				protocolRequestCarPoolMetadata,
				protocolRequestCarPoolMetadata.carBrand.carBrandId,
				aCarBrandEO.getCarBrandId(),
				aProtocolRequestCarPoolEO -> {
					aProtocolRequestCarPoolEO.setCarBrand(null);
					aProtocolRequestCarPoolEO.setCarBrandName(aCarBrandEO.getExternalItemCodeOrDefault());
				},
				getQueryDslTemplate());

		deleteData(aCarBrandEO);
	}

	@Override
	public boolean resolveIsCarBrandReferenced(BCcDataId aCarBrandId) {

		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				new ArrayList<>(Collections.singletonList(
						BCcgCustomerCarPoolEOMetadata.customerCarPool)),
				new ArrayList<>(Collections.singletonList(
						BCcgCustomerCarPoolEOMetadata.customerCarPool.carBrand.carBrandId)),
				aCarBrandId,
				getQueryDslTemplate());

		return referenced;
	}

	@Override
	public List<BCcCarBrandEO> getCarBrandList(
			String aName,
			String aCode,
			BCcDataId aMarketId,
			Integer aYear,
			Boolean aCarBrandConfigurationExist) {

		BCcgCarBrandEOMetadata metadata = BCcgCarBrandEOMetadata.carBrand;
		HibernateQuery<BCcCarBrandEO> query = createDetachedQueryFrom(metadata);

		if (aName != null) {
			query.where(metadata.carBrandName.eq(aName));
		}
		if (aCode != null) {
			query.where(metadata.carBrandCode.eq(aCode));
		}
		if (aYear != null || aMarketId != null || aCarBrandConfigurationExist != null) {
			if (aCarBrandConfigurationExist == null) {
				throw new IllegalArgumentException("Car brand configuration exist condition must be specified!");
			}

			BCcgCarBrandConfigurationEOMetadata carBrandConfigurationMetadata = BCcgCarBrandConfigurationEOMetadata.carBrandConfiguration;
			HibernateQuery<BCcCarBrandConfigurationEO> subQuery = createDetachedQueryFrom(carBrandConfigurationMetadata);

			subQuery.where(carBrandConfigurationMetadata.carBrand.eq(metadata));
			if (aMarketId != null) {
				subQuery.where(carBrandConfigurationMetadata.market.marketId.eq(aMarketId));
			}
			if (aYear != null) {
				subQuery.where(carBrandConfigurationMetadata.year.eq(aYear));
			}

			query.where(aCarBrandConfigurationExist ? subQuery.exists() : subQuery.notExists());
		}

		List<BCcCarBrandEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCcCarBrandEO> getSortedCarBrandList(BCcDataId aMarketId, Integer aYear) {
		BCcgCarBrandEOMetadata carBrandMetadata = BCcgCarBrandEOMetadata.carBrand;
		HibernateQuery<BCcCarBrandEO> query = createDetachedQueryFrom(carBrandMetadata);

		if (aYear == null || aMarketId == null) {
			throw new IllegalArgumentException("Year/market are mandatory!");
		}

		BCcgCarBrandConfigurationEOMetadata carBrandConfigurationMetadata = BCcgCarBrandConfigurationEOMetadata.carBrandConfiguration;
		query.innerJoin(carBrandConfigurationMetadata)
				.on(carBrandConfigurationMetadata.carBrand.eq(carBrandMetadata)
						.and(carBrandConfigurationMetadata.market.marketId.eq(aMarketId))
						.and(carBrandConfigurationMetadata.year.eq(aYear)));

		query.orderBy(carBrandConfigurationMetadata.sortOrder.asc());

		List<BCcCarBrandEO> list = findAll(query);
		return list;
	}

	@Override
	public BCcCarBrandConfigurationEO findCarBrandConfiguration(BCcDataId aCarBrandId, BCcDataId aMarketId, Integer aYear) {
		BCcgCarBrandConfigurationEOMetadata metadata = BCcgCarBrandConfigurationEOMetadata.carBrandConfiguration;
		HibernateQuery<BCcCarBrandConfigurationEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.carBrand.carBrandId.eq(aCarBrandId));
		query.where(metadata.market.marketId.eq(aMarketId));
		query.where(metadata.year.eq(aYear));

		BCcCarBrandConfigurationEO carBrandConfigurationEO = findUniqueByQuery(query, false);
		return carBrandConfigurationEO;
	}

	@Override
	public BCcCarBrandConfigurationEO getCarBrandConfiguration(BCcDataId aCarBrandConfigurationId, LockMode aLockMode) {
		BCcCarBrandConfigurationEO carBrandConfigurationEO = resolveData(BCcCarBrandConfigurationEO.class, aCarBrandConfigurationId, aLockMode);
		return carBrandConfigurationEO;
	}

	@Override
	public BCcCarBrandConfigurationEO insertCarBrandConfiguration(BCcCarBrandConfigurationEO aCarBrandConfigurationEO) {
		BCcCarBrandConfigurationEO carBrandConfigurationEO = insertData(aCarBrandConfigurationEO, true);
		carBrandConfigurationEO.getCarBrand().getCarBrandConfigurationCollection().add(carBrandConfigurationEO);
		return carBrandConfigurationEO;
	}

	@Override
	public void deleteCarBrandConfiguration(BCcCarBrandConfigurationEO aCarBrandConfigurationEO) {
		aCarBrandConfigurationEO.getCarBrand().getCarBrandConfigurationCollection().remove(aCarBrandConfigurationEO);
		deleteData(aCarBrandConfigurationEO);
	}

	@Override
	public List<BCcCarBrandConfigurationEO> getCarBrandConfigurationList(BCcDataId aCarBrandId, BCcDataId aMarketId, Integer aYear) {
		BCcgCarBrandConfigurationEOMetadata metadata = BCcgCarBrandConfigurationEOMetadata.carBrandConfiguration;
		HibernateQuery<BCcCarBrandConfigurationEO> query = createDetachedQueryFrom(metadata);

		if (aCarBrandId != null) {
			query.where(metadata.carBrand.carBrandId.eq(aCarBrandId));
		}
		if (aMarketId != null) {
			query.where(metadata.market.marketId.eq(aMarketId));
		}
		if (aYear != null) {
			query.where(metadata.year.eq(aYear));
		}
		query.orderBy(metadata.sortOrder.asc());

		List<BCcCarBrandConfigurationEO> list = findAll(query);
		return list;
	}

	@Override
	public List<Integer> getCarBrandConfigurationYearList(BCcDataId aMarketId) {
		BCcgCarBrandConfigurationEOMetadata metadata = BCcgCarBrandConfigurationEOMetadata.carBrandConfiguration;
		HibernateQuery<Integer> query = createDetachedQueryFrom(metadata);

		if (aMarketId != null) {
			query.where(metadata.market.marketId.eq(aMarketId));
		}
		query.select(metadata.year).distinct();
		query.orderBy(metadata.year.asc());

		List<Integer> list = findAll(query);
		return list;
	}

	@Override
	public boolean resolveIsCarBrandConfigurationReferenced(BCcDataId aCarBrandConfigurationId) {

		BCcgCarBrandConfigurationEOMetadata carBrandConfigurationMetadata = BCcgCarBrandConfigurationEOMetadata.carBrandConfiguration;
		HibernateQuery<BCcCarBrandConfigurationEO> query = createDetachedQueryFrom(carBrandConfigurationMetadata);

		BCcgCustomerCarPoolEOMetadata customerCarPoolMetadata = BCcgCustomerCarPoolEOMetadata.customerCarPool;

		query.innerJoin(customerCarPoolMetadata)
				.on(customerCarPoolMetadata.carBrand.eq(carBrandConfigurationMetadata.carBrand));
		query.where(customerCarPoolMetadata.customerCarPoolProfile.year.eq(carBrandConfigurationMetadata.year));
		query.where(carBrandConfigurationMetadata.carBrandConfigurationId.eq(aCarBrandConfigurationId));

		boolean exists = getExist(query.select(carBrandConfigurationMetadata.carBrandConfigurationId));
		return exists;
	}

	@Override
	public BCcExternalCarBrandEO findExternalCarBrand(BCcDataId aExternalSystemId, BCcDataId aMarketId, String aExternalDataIdent) {

		BCcgExternalCarBrandEOMetadata metadata = BCcgExternalCarBrandEOMetadata.externalCarBrand;
		HibernateQuery<BCcExternalCarBrandEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.externalSystem.externalSystemId.eq(aExternalSystemId));
		query.where(metadata.market.marketId.eq(aMarketId));
		query.where(metadata.externalDataIdent.eq(aExternalDataIdent));

		BCcExternalCarBrandEO externalCarBrandEO = findUniqueByQuery(query, false);
		return externalCarBrandEO;
	}

	@Override
	public BCcExternalCarBrandEO findExternalCarBrand(BCcDataId aExternalSystemId, BCcDataId aMarketId, BCcDataId aCarBrandId) {
		BCcgExternalCarBrandEOMetadata metadata = BCcgExternalCarBrandEOMetadata.externalCarBrand;
		HibernateQuery<BCcExternalCarBrandEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.externalSystem.externalSystemId.eq(aExternalSystemId));
		query.where(metadata.market.marketId.eq(aMarketId));
		query.where(metadata.carBrand.carBrandId.eq(aCarBrandId));

		BCcExternalCarBrandEO externalCarBrandEO = findUniqueByQuery(query, false);
		return externalCarBrandEO;
	}

	@Override
	public BCcExternalCarBrandEO insertExternalCarBrand(BCcExternalCarBrandEO aExternalCarBrandEO) {
		BCcExternalCarBrandEO externalCarBrandEO = insertData(aExternalCarBrandEO, true);
		externalCarBrandEO.getCarBrand().getExternalCarBrandCollection().add(externalCarBrandEO);

		return externalCarBrandEO;
	}

	@Override
	public List<BCcExternalCarBrandEO> getExternalCarBrandList(
			BCcDataId aExternalSystemId,
			BCcDataId aMarketId,
			Collection<BCcDataId> aCarBrandIdCollection) {
		BCcgExternalCarBrandEOMetadata metadata = BCcgExternalCarBrandEOMetadata.externalCarBrand;
		HibernateQuery<BCcExternalCarBrandEO> query = createDetachedQueryFrom(metadata);

		if (aExternalSystemId != null) {
			query.where(metadata.market.marketId.eq(aMarketId));
		}
		if (aMarketId != null) {
			query.where(metadata.externalSystem.externalSystemId.eq(aExternalSystemId));
		}
		if (aCarBrandIdCollection != null) {
			query.where(metadata.carBrand.carBrandId.in(aCarBrandIdCollection, false));
		}

		List<BCcExternalCarBrandEO> externalCarBrandEO = findAll(query);
		return externalCarBrandEO;
	}

	/* Car segment */

	@Override
	public BCcCarSegmentEO getCarSegment(BCcDataId aCarSegmentId, LockMode aLockMode) {
		BCcCarSegmentEO carSegmentEO = resolveData(BCcCarSegmentEO.class, aCarSegmentId, aLockMode);
		return carSegmentEO;
	}

	@Override
	public BCcCarSegmentEO findEstimatedCarSegment(BCnCarUtilizationType aCarUtilizationType) {
		BCcgCarSegmentEOMetadata metadata = BCcgCarSegmentEOMetadata.carSegment;
		HibernateQuery<BCcCarSegmentEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.isEstimatedTotal.isTrue());
		if (aCarUtilizationType == null) {
			query.where(metadata.carUtilizationType.isNull());
		}
		else {
			query.where(metadata.carUtilizationType.eq(aCarUtilizationType));
		}

		BCcCarSegmentEO carSegmentEO = findUniqueByQuery(query, false);
		return carSegmentEO;
	}

	@Override
	public BCcCarSegmentEO insertCarSegment(BCcCarSegmentEO aCarSegmentEO) {
		BCcCarSegmentEO carSegmentEO = insertData(aCarSegmentEO, true);
		return carSegmentEO;
	}

	@Override
	public void deleteCarSegment(BCcCarSegmentEO aCarSegmentEO) {
		deleteData(aCarSegmentEO);
	}

	@Override
	public boolean resolveIsCarSegmentReferenced(BCcDataId aCarSegmentId) {

		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				new ArrayList<>(Collections.singletonList(
						BCcgCustomerCarPoolEOMetadata.customerCarPool)),
				new ArrayList<>(Collections.singletonList(
						BCcgCustomerCarPoolEOMetadata.customerCarPool.carSegment.carSegmentId)),
				aCarSegmentId,
				getQueryDslTemplate());

		return referenced;
	}

	@Override
	public List<BCcCarSegmentEO> getCarSegmentList(String aName, String aCode, Integer aYear, Boolean aCarSegmentConfigurationExist) {
		BCcgCarSegmentEOMetadata metadata = BCcgCarSegmentEOMetadata.carSegment;
		HibernateQuery<BCcCarSegmentEO> query = createDetachedQueryFrom(metadata);

		if (aName != null) {
			query.where(metadata.carSegmentName.eq(aName));
		}
		if (aCode != null) {
			query.where(metadata.carSegmentCode.eq(aCode));
		}

		if (aYear != null || aCarSegmentConfigurationExist != null) {
			if (aCarSegmentConfigurationExist == null) {
				throw new IllegalArgumentException("Car segment configuration exist condition must be specified!");
			}

			BCcgCarSegmentConfigurationEOMetadata carSegmentConfigurationMetadata = BCcgCarSegmentConfigurationEOMetadata.carSegmentConfiguration;
			HibernateQuery<BCcCarSegmentConfigurationEO> subQuery = createDetachedQueryFrom(carSegmentConfigurationMetadata);

			subQuery.where(carSegmentConfigurationMetadata.carSegment.eq(metadata));
			if (aYear != null) {
				subQuery.where(carSegmentConfigurationMetadata.year.eq(aYear));
			}

			query.where(aCarSegmentConfigurationExist ? subQuery.exists() : subQuery.notExists());
		}

		List<BCcCarSegmentEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCcCarSegmentEO> getSortedCarSegmentList(
			Integer aYear,
			Boolean aIsCarUtilizationEstimatedTotal,
			Boolean aIsEstimatedTotal) {
		BCcgCarSegmentEOMetadata carSegmentMetadata = BCcgCarSegmentEOMetadata.carSegment;
		HibernateQuery<BCcCarSegmentEO> query = createDetachedQueryFrom(carSegmentMetadata);

		if (aYear == null) {
			throw new IllegalArgumentException("Year must be defined!");
		}

		BCcgCarSegmentConfigurationEOMetadata carSegmentConfigurationMetadata = BCcgCarSegmentConfigurationEOMetadata.carSegmentConfiguration;
		query.innerJoin(carSegmentConfigurationMetadata)
				.on(carSegmentConfigurationMetadata.carSegment.eq(carSegmentMetadata)
						.and(carSegmentConfigurationMetadata.year.eq(aYear)));

		if (aIsCarUtilizationEstimatedTotal != null) {
			if (aIsCarUtilizationEstimatedTotal) {
				query.where(carSegmentMetadata.isEstimatedTotal.eq(true).and(carSegmentMetadata.carUtilizationType.isNotNull()));
			}
			else {
				query.where(carSegmentMetadata.isEstimatedTotal.eq(false).or(carSegmentMetadata.carUtilizationType.isNull()));
			}
		}
		if (aIsEstimatedTotal != null) {
			query.where(carSegmentMetadata.isEstimatedTotal.eq(aIsEstimatedTotal));
		}

		query.orderBy(carSegmentConfigurationMetadata.sortOrder.asc());

		List<BCcCarSegmentEO> list = findAll(query);
		return list;
	}

	@Override
	public BCcCarSegmentConfigurationEO findCarSegmentConfiguration(BCcDataId aCarSegmentId, Integer aYear) {
		BCcgCarSegmentConfigurationEOMetadata metadata = BCcgCarSegmentConfigurationEOMetadata.carSegmentConfiguration;
		HibernateQuery<BCcCarSegmentConfigurationEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.carSegment.carSegmentId.eq(aCarSegmentId));
		query.where(metadata.year.eq(aYear));

		BCcCarSegmentConfigurationEO carSegmentConfigurationEO = findUniqueByQuery(query, false);
		return carSegmentConfigurationEO;
	}

	@Override
	public BCcCarSegmentConfigurationEO findEstimatedCarSegmentConfiguration(
			Integer aYear,
			BCnCarUtilizationType aCarUtilizationType) {
		BCcgCarSegmentConfigurationEOMetadata metadata = BCcgCarSegmentConfigurationEOMetadata.carSegmentConfiguration;
		HibernateQuery<BCcCarSegmentConfigurationEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.carSegment.isEstimatedTotal.isTrue());
		query.where(metadata.year.eq(aYear));

		if (aCarUtilizationType == null) {
			query.where(metadata.carSegment.carUtilizationType.isNull());
		}
		else {
			query.where(metadata.carSegment.carUtilizationType.eq(aCarUtilizationType));
		}

		BCcCarSegmentConfigurationEO carSegmentConfigurationEO = findUniqueByQuery(query, false);
		return carSegmentConfigurationEO;
	}

	@Override
	public BCcCarSegmentConfigurationEO getCarSegmentConfiguration(BCcDataId aCarSegmentConfigurationId, LockMode aLockMode) {
		BCcCarSegmentConfigurationEO carSegmentConfigurationEO = resolveData(BCcCarSegmentConfigurationEO.class, aCarSegmentConfigurationId,
				aLockMode);
		return carSegmentConfigurationEO;
	}

	@Override
	public BCcCarSegmentConfigurationEO insertCarSegmentConfiguration(BCcCarSegmentConfigurationEO aCarSegmentConfigurationEO) {
		BCcCarSegmentConfigurationEO carSegmentConfigurationEO = insertData(aCarSegmentConfigurationEO, true);
		carSegmentConfigurationEO.getCarSegment().getCarSegmentConfigurationCollection().add(carSegmentConfigurationEO);
		return carSegmentConfigurationEO;
	}

	@Override
	public void deleteCarSegmentConfiguration(BCcCarSegmentConfigurationEO aCarSegmentConfigurationEO) {
		aCarSegmentConfigurationEO.getCarSegment().getCarSegmentConfigurationCollection().remove(aCarSegmentConfigurationEO);
		deleteData(aCarSegmentConfigurationEO);
	}

	@Override
	public List<BCcCarSegmentConfigurationEO> getCarSegmentConfigurationList(
			BCcDataId aCarSegmentId,
			Integer aYear,
			Boolean aIsEstimatedTotal) {
		BCcgCarSegmentConfigurationEOMetadata metadata = BCcgCarSegmentConfigurationEOMetadata.carSegmentConfiguration;
		HibernateQuery<BCcCarSegmentConfigurationEO> query = createDetachedQueryFrom(metadata);

		if (aCarSegmentId != null) {
			query.where(metadata.carSegment.carSegmentId.eq(aCarSegmentId));
		}
		if (aYear != null) {
			query.where(metadata.year.eq(aYear));
		}
		if (aIsEstimatedTotal != null) {
			query.where(metadata.carSegment.isEstimatedTotal.eq(aIsEstimatedTotal));
		}
		query.orderBy(metadata.sortOrder.asc());

		List<BCcCarSegmentConfigurationEO> list = findAll(query);
		return list;
	}

	@Override
	public List<Integer> getCarSegmentConfigurationYearList() {
		BCcgCarSegmentConfigurationEOMetadata metadata = BCcgCarSegmentConfigurationEOMetadata.carSegmentConfiguration;
		HibernateQuery<Integer> query = createDetachedQueryFrom(metadata);

		query.select(metadata.year).distinct();
		query.orderBy(metadata.year.asc());

		List<Integer> list = findAll(query);
		return list;
	}

	@Override
	public boolean resolveIsCarSegmentConfigurationReferenced(BCcDataId aCarSegmentConfigurationId) {

		BCcgCarSegmentConfigurationEOMetadata carSegmentConfigurationMetadata = BCcgCarSegmentConfigurationEOMetadata.carSegmentConfiguration;
		HibernateQuery<BCcCarSegmentConfigurationEO> query = createDetachedQueryFrom(carSegmentConfigurationMetadata);

		BCcgCustomerCarPoolEOMetadata customerCarPoolMetadata = BCcgCustomerCarPoolEOMetadata.customerCarPool;

		query.innerJoin(customerCarPoolMetadata).on(customerCarPoolMetadata.carSegment.eq(carSegmentConfigurationMetadata.carSegment));
		query.where(customerCarPoolMetadata.customerCarPoolProfile.year.eq(carSegmentConfigurationMetadata.year));
		query.where(carSegmentConfigurationMetadata.carSegmentConfigurationId.eq(aCarSegmentConfigurationId));

		boolean exists = getExist(query.select(carSegmentConfigurationMetadata.carSegmentConfigurationId));
		return exists;
	}

	@Override
	public BCcCarSegmentDescriptionEO insertCarSegmentDescription(BCcCarSegmentDescriptionEO aCarSegmentDescriptionEO) {
		BCcCarSegmentDescriptionEO carSegmentDescriptionEO = insertData(aCarSegmentDescriptionEO, true);
		carSegmentDescriptionEO.getCarSegment().getCarSegmentDescriptionCollection().add(carSegmentDescriptionEO);
		return carSegmentDescriptionEO;
	}
}
