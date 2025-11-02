package com.bcpraha.prj.sdbp.dal.dao.planning.monetary;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.spring.orm.hibernate.BCsQueryDslDaoUtils;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionVersionState;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiTocTextBlockItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiTocTextBlockPromoteActionItemOTO;
import com.bcpraha.prj.sdbp.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcTocCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcTocTextBlockEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcTocTextBlockTransactionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionTocTextBlockEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgTocCategoryEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgTocTextBlockTransactionEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcgSystemConfigurationEOMetadata;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcTocTextBlockDAO}
 * </p>
 * <p>
 * Description: Toc Text Block DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 01.09.2022 10:54
 */
@Repository
public class BCcTocTextBlockDAO extends BCcCommonDAO implements BCiTocTextBlockDAO {

	@Override
	public BCcTocTextBlockEO getTocTextBlock(BCcDataId aTocTextBlockId, LockMode aLockMode) {
		return resolveData(BCcTocTextBlockEO.class, aTocTextBlockId, aLockMode);
	}

	@Override
	public BCcTocTextBlockEO insertTocTextBlock(BCcTocTextBlockEO aTocTextBlockEO) {
		return insertData(aTocTextBlockEO, true);
	}

	@Override
	public void deleteTocTextBlock(BCcTocTextBlockEO aTocTextBlockEO) {
		deleteData(aTocTextBlockEO);
	}

	@Override
	public String generateTocTextBlockCode() {
		BCcgSystemConfigurationEOMetadata metadata = BCcgSystemConfigurationEOMetadata.systemConfiguration;
		HibernateQuery<BCcSystemConfigurationEO> query = createDetachedQueryFrom(metadata);

		BCcSystemConfigurationEO systemConfigurationEO = findUniqueByQuery(query, true);

		String correctionPlanningParameterCode = String.format("%06d", systemConfigurationEO.getNextTocTextBlockNumber());
		systemConfigurationEO.setNextTocTextBlockNumber(systemConfigurationEO.getNextTocTextBlockNumber() + 1);

		return correctionPlanningParameterCode;
	}

	@Override
	public boolean resolveIsTocTextBlockReferenced(BCcDataId aTocTextBlockId) {

		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				new ArrayList<>(List.of(
						BCcgPromoteActionTocTextBlockEOMetadata.promoteActionTocTextBlock)),
				new ArrayList<>(List.of(
						BCcgPromoteActionTocTextBlockEOMetadata.promoteActionTocTextBlock.tocTextBlock.tocTextBlockId)),
				aTocTextBlockId,
				getQueryDslTemplate());

		return referenced;
	}

	@Override
	public List<BCiTocTextBlockItemOTO> getTocTextBlockItemList(BCcDataId aTransactionId, Boolean aActive, BCiDataFilterITO<?> aDataFilter) {
		BCcTocTextBlockQueryBuilder queryBuilder = createTocTextBlockQueryBuilder(aActive);
		HibernateQuery<BCiTocTextBlockItemOTO> query = queryBuilder.buildQuery(aTransactionId, aDataFilter, true, true);

		List<BCiTocTextBlockItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getTocTextBlockItemCount(BCcDataId aTransactionId, Boolean aActive, BCiDataFilterITO<?> aDataFilter) {
		BCcTocTextBlockQueryBuilder queryBuilder = createTocTextBlockQueryBuilder(aActive);
		HibernateQuery<BCiTocTextBlockItemOTO> query = queryBuilder.buildQuery(aTransactionId, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcTocTextBlockQueryBuilder createTocTextBlockQueryBuilder(Boolean aActive) {
		return new BCcTocTextBlockQueryBuilder(aActive);
	}

	@Override
	public List<BCiTocTextBlockPromoteActionItemOTO> getTocTextBlockPromoteActionItemList(
			BCcDataId aTocTextBlockId,
			Collection<BCnPromoteActionVersionState> aPromoteActionVersionStateCollection,
			BCiDataFilterITO<?> aDataFilter) {
		BCcTocTextBlockPromoteActionQueryBuilder queryBuilder = createTocTextBlockPromoteActionQueryBuilder(
				aTocTextBlockId,
				aPromoteActionVersionStateCollection);
		HibernateQuery<BCiTocTextBlockPromoteActionItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiTocTextBlockPromoteActionItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getTocTextBlockPromoteActionItemCount(
			BCcDataId aTocTextBlockId,
			Collection<BCnPromoteActionVersionState> aPromoteActionVersionStateCollection,
			BCiDataFilterITO<?> aDataFilter) {
		BCcTocTextBlockPromoteActionQueryBuilder queryBuilder = createTocTextBlockPromoteActionQueryBuilder(
				aTocTextBlockId,
				aPromoteActionVersionStateCollection);
		HibernateQuery<BCiTocTextBlockPromoteActionItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long itemCount = getCount(query);
		return itemCount;
	}

	private BCcTocTextBlockPromoteActionQueryBuilder createTocTextBlockPromoteActionQueryBuilder(
			BCcDataId aTocTextBlockId,
			Collection<BCnPromoteActionVersionState> aPromoteActionVersionStateCollection) {
		return new BCcTocTextBlockPromoteActionQueryBuilder(aTocTextBlockId, aPromoteActionVersionStateCollection);
	}

	@Override
	public BCcTocTextBlockTransactionEO findTocTextBlockTransaction(BCcDataId aTocTextBlockId, BCcDataId aTransactionId) {
		BCcgTocTextBlockTransactionEOMetadata metadata = BCcgTocTextBlockTransactionEOMetadata.tocTextBlockTransaction;
		return findUniqueByPredicates(
				metadata,
				false,
				metadata.tocTextBlock.tocTextBlockId.eq(aTocTextBlockId),
				metadata.transaction.transactionId.eq(aTransactionId));
	}

	@Override
	public List<BCcTocTextBlockTransactionEO> getTocTextBlockTransactionList(BCcDataId aTransactionId, Boolean aIsSelected) {
		BCcgTocTextBlockTransactionEOMetadata metadata = BCcgTocTextBlockTransactionEOMetadata.tocTextBlockTransaction;
		HibernateQuery<BCcTocTextBlockTransactionEO> query = createDetachedQueryFrom(metadata);

		if (aTransactionId != null) {
			query.where(metadata.transaction.transactionId.eq(aTransactionId));
		}
		if (aIsSelected != null) {
			query.where(metadata.isSelected.eq(aIsSelected));
		}

		return findAll(query);
	}

	@Override
	public BCcTocTextBlockTransactionEO insertTocTextBlockTransaction(BCcTocTextBlockTransactionEO aTocTextBlockTransactionEO) {
		return insertData(aTocTextBlockTransactionEO, true);
	}

	@Override
	public BCcTocCategoryEO getTocCategory(BCcDataId aTocCategoryId, LockMode aLockMode) {
		return resolveData(BCcTocCategoryEO.class, aTocCategoryId, aLockMode);
	}

	@Override
	public List<BCcTocCategoryEO> getTocCategoryList() {
		return findAll(BCcgTocCategoryEOMetadata.tocCategory);
	}

}
