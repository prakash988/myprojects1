package com.bcpraha.prj.sdsc.dal.dao.competition.salesman;

import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarBrand;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCiDistrictRankingItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCiRegionRankingItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCiSalesmanRankingFlatItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCiSalesmanRankingInfoItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCiSalesmanRankingReportItemOTO;
import com.bcpraha.prj.sdsc.dal.common.competition.BCiRankingEvaluationData;
import com.bcpraha.prj.sdsc.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSaleEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSaleForceValidationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesmanGroupDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesmanGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesmanParticipationEO;

/**
 * <p>
 * Title: {@link BCiSalesCompetitionDAO}
 * </p>
 * <p>
 * Description: Sales competition DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.08.2017 16:40
 */
public interface BCiSalesCompetitionDAO extends BCiCommonDAO {

	/**
	 * @param aTrophyStepId the identifier if the trophy step
	 * @param aSaleRegistrationStartDateStartDate sale registration start date
	 * @param aSaleRegistrationStartDateEndDate sale registration end date
	 * @param aDisplayUntilStartDate display until start date
	 * @param aDisplayUntilEndDate display until end date
	 * @return the sales competition list
	 */
	List<BCcSalesCompetitionEO> getSalesCompetitionList(
			BCcDataId aTrophyStepId,
			Date aSaleRegistrationStartDateStartDate,
			Date aSaleRegistrationStartDateEndDate,
			Date aDisplayUntilStartDate,
			Date aDisplayUntilEndDate);

	/**
	 * Gets the sales evaluation group
	 *
	 * @param aSaleEvaluationGroupId the identifier of the sale evaluation group
	 * @param aLockMode the lock mode
	 * @return the sales evaluation group
	 */
	BCcSaleEvaluationGroupEO getSaleEvaluationGroup(BCcDataId aSaleEvaluationGroupId, LockMode aLockMode);

	/**
	 * Finds sale evaluation group
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @param aSalesmanId the identifier of the salesman
	 * @return sale evaluation group
	 */
	BCcSaleEvaluationGroupEO findSaleEvaluationGroup(BCcDataId aCompetitionId, BCcDataId aSalesmanId);

	/**
	 * Finds the salesman group definition
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @param aSalesmanId the identifier of the salesman
	 * @return the salesman group definition
	 */
	BCcSalesmanGroupDefinitionEO findSalesmanGroupDefinition(BCcDataId aCompetitionId, BCcDataId aSalesmanId);

	/**
	 * Gets salesman group definition
	 *
	 * @param aSalesmanGroupDefinitionId identifier of the salesman groupd definition
	 * @param aLockMode lock mode
	 * @return salesman group definition
	 */
	BCcSalesmanGroupDefinitionEO getSalesmanGroupDefinition(BCcDataId aSalesmanGroupDefinitionId, LockMode aLockMode);

	/**
	 * Gets the list of the salesman groups
	 *
	 * @param aCompetitionId the identifier of competition
	 * @return the list of the salesman groups
	 */
	List<BCcSalesmanGroupDefinitionEO> getSalesmanGroupDefinitionList(BCcDataId aCompetitionId);

	/* Sale evaluation */

	/**
	 * Finds sale evaluation
	 *
	 * @param aSaleRegistrationId the sale registration id
	 * @param aSaleEvaluationGroupId the sale evaluation group id
	 * @return sale evaluation
	 */
	BCcSaleEvaluationEO findSaleEvaluation(BCcDataId aSaleRegistrationId, BCcDataId aSaleEvaluationGroupId);

	/**
	 * Gets sale evaluation
	 *
	 * @param aSaleEvaluationId the identifier of the sale evaluation
	 * @param aLockMode lock mode
	 * @return sale evaluation
	 */
	BCcSaleEvaluationEO getSaleEvaluation(BCcDataId aSaleEvaluationId, LockMode aLockMode);

	/**
	 * Inserts sale evaluation
	 *
	 * @param aSaleEvaluationEO sale evaluation
	 * @return inserted sale evaluation
	 */
	BCcSaleEvaluationEO insertSaleEvaluation(BCcSaleEvaluationEO aSaleEvaluationEO);

	/**
	 * Deletes sale evaluation
	 *
	 * @param aSaleEvaluationEO sale evaluation EO
	 */
	void deleteSaleEvaluation(BCcSaleEvaluationEO aSaleEvaluationEO);

	/**
	 * Resolves all sale evaluations for the sale registration
	 *
	 * @param aSaleRegistrationId Identifier of the sale registration
	 * @param aSalesCompetitionIds Array of identifiers of the sales competitions
	 * @return all sale evaluations
	 */
	List<BCcSaleEvaluationEO> getSaleEvaluationList(BCcDataId aSaleRegistrationId, BCcDataId[] aSalesCompetitionIds);

	/**
	 * Resolves count of sale evaluations which have been registered by the salesman, region or
	 * district in the context of the sales competitions
	 *
	 * @param aSalesCompetitionIds Array of sales competition identifiers
	 * @param aSaleEvaluationGroupId Identifier of the sale evaluation group
	 * @param aExcludedSaleEvaluationId Identifier of the excluded sale evaluation
	 * @param aCarBrand car brand
	 * @param aSellingStartDate Selling start date
	 * @param aSellingEndDate Selling end date
	 * @param aRegionId Identifier of the region
	 * @param aDistrictId Identifier of the district
	 * @param aSalesmanId Identifier of the salesman
	 * @param aSalesmanGroupDefinitionId Identifier of the salesman group definition
	 * @param aCustomerName customer name
	 * @param aCustomerCategoryCode customer category code
	 * @return count of sale evaluations
	 */
	Long getSaleEvaluationCount(
			BCcDataId[] aSalesCompetitionIds,
			BCcDataId aSaleEvaluationGroupId,
			BCcDataId aExcludedSaleEvaluationId,
			BCnCarBrand aCarBrand, Date aSellingStartDate,
			Date aSellingEndDate,
			BCcDataId aRegionId,
			BCcDataId aDistrictId,
			BCcDataId aSalesmanId,
			BCcDataId aSalesmanGroupDefinitionId,
			String aCustomerName,
			String aCustomerCategoryCode);


	/* Sale force validation */

	/**
	 * @param aSaleRegistrationId sale registration id
	 * @param aSaleCompetitionId sale competition id
	 * @return sale force validation
	 */
	BCcSaleForceValidationEO findSaleForceValidation(BCcDataId aSaleRegistrationId, BCcDataId aSaleCompetitionId);

	/**
	 * @param aSaleForceValidationEO sale force validation EO
	 * @return new sale force validation
	 */
	BCcSaleForceValidationEO insertSaleForceValidation(BCcSaleForceValidationEO aSaleForceValidationEO);

	/**
	 * @param aSaleForceValidationEO sale force validation EO
	 */
	void deleteSaleForceValidation(BCcSaleForceValidationEO aSaleForceValidationEO);

	/**
	 * Gets sale force validation list
	 *
	 * @param aSaleRegistrationId sale registration id
	 * @return sale force validation EO
	 */
	List<BCcSaleForceValidationEO> getSaleForceValidationList(BCcDataId aSaleRegistrationId);

	/* Salesman group */

	/**
	 * Finds salesman group
	 *
	 * @param aSalesmanGroupDefinitionId Identifier of the salesman group definition
	 * @param aSalesmanId Identifier of the salesman
	 * @return salesman group or <code>null</code>
	 */
	BCcSalesmanGroupEO findSalesmanGroup(BCcDataId aSalesmanGroupDefinitionId, BCcDataId aSalesmanId);

	/**
	 * Inserts salesman group
	 *
	 * @param aSalesmanGroupEO the salesman group EO
	 * @return inserted salesman group EO
	 */
	BCcSalesmanGroupEO insertSalesmanGroup(BCcSalesmanGroupEO aSalesmanGroupEO);

	/**
	 * Deletes salesman group
	 *
	 * @param aSalesmanGroupEO salesman group
	 */
	void deleteSalesmanGroup(BCcSalesmanGroupEO aSalesmanGroupEO);

	/**
	 * Gets salesman group list
	 *
	 * @param aSalesmanGroupDefinitionId Identifier of the salesman group definition
	 * @param aSalesmanIdCollection Identifiers of the salesman
	 * @param aSalesCompetitionIds Array of identifiers of the sales competitions
	 * @return salesman group list
	 */
	List<BCcSalesmanGroupEO> getSalesmanGroupList(
			BCcDataId aSalesmanGroupDefinitionId,
			Collection<BCcDataId> aSalesmanIdCollection,
			BCcDataId[] aSalesCompetitionIds);

	/**
	 * Finds the salesman participation
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @param aSalesmanId the identifier of the salesman
	 * @return the salesman participation or <code>null</code>
	 */
	BCcSalesmanParticipationEO findSalesmanParticipation(BCcDataId aCompetitionId, BCcDataId aSalesmanId);

	/**
	 * Inserts the salesman participation
	 *
	 * @param aSalesmanParticipationEO the salesman participation
	 * @return inserted the salesman participation
	 */
	BCcSalesmanParticipationEO insertSalesmanParticipation(BCcSalesmanParticipationEO aSalesmanParticipationEO);

	/* Ranking */

	/**
	 * Gets ranking evaluation list
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @param aSalesmanGroupDefinitionId the identifier of the salesman group definition
	 * @return salesman evaluation list
	 */
	List<BCiRankingEvaluationData> getRankingEvaluationList(BCcDataId aCompetitionId, BCcDataId aSalesmanGroupDefinitionId);

	/**
	 * Gets salesman ranking flat list
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @param aSalesmanGroupDefinitionId the identifier of the salesman group definition
	 * @param aDataFilter data filter.
	 * @return salesman ranking flat list
	 */
	List<BCiSalesmanRankingFlatItemOTO> getSalesmanRankingFlatItemList(
			BCcDataId aCompetitionId,
			BCcDataId aSalesmanGroupDefinitionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets salesman ranking flat count
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @param aSalesmanGroupDefinitionId the identifier of the salesman group definition
	 * @param aDataFilter the data filter
	 * @return salesman ranking count
	 */
	Long getSalesmanRankingCount(
			BCcDataId aCompetitionId,
			BCcDataId aSalesmanGroupDefinitionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets the position of the forum topic article in the result set
	 *
	 * @param aCompetitionId Identifier of the competition
	 * @param aSalesmanGroupDefinitionId Identifier of the salesman group definition
	 * @param aSalesmanId Identifier of the salesman
	 * @param aDataFilter the data filter
	 * @return position of the article in the result set
	 */
	BCiRecordPositionInResultSetOTO getSalesmanRankingPositionByFilter(
			BCcDataId aCompetitionId,
			BCcDataId aSalesmanGroupDefinitionId,
			BCcDataId aSalesmanId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets salesman ranking info list for top salesman (ordered by position)
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @param aSalesmanGroupDefinitionId the identifier of the salesman group definition
	 * @param aExcludedSalesmanIdCollection the collection of the excluded salesman ids
	 * @param aStartIndex the start index
	 * @param aRecordCount record count
	 * @return the top salesman ranking info list
	 */
	List<BCiSalesmanRankingInfoItemOTO> getTopSalesmanRankingInfoList(
			BCcDataId aCompetitionId,
			BCcDataId aSalesmanGroupDefinitionId,
			Collection<BCcDataId> aExcludedSalesmanIdCollection,
			Integer aStartIndex,
			Integer aRecordCount);

	/**
	 * Gets district ranking flat list
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @param aSalesmanGroupDefinitionId the identifier of the salesman group definition
	 * @param aDataFilter data filter.
	 * @return district ranking flat list
	 */
	List<BCiDistrictRankingItemOTO> getDistrictRankingItemList(
			BCcDataId aCompetitionId, BCcDataId aSalesmanGroupDefinitionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets district ranking flat count
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @param aSalesmanGroupDefinitionId the identifier of the salesman group definition
	 * @param aDataFilter the data filter
	 * @return district ranking count
	 */
	Long getDistrictRankingCount(
			BCcDataId aCompetitionId,
			BCcDataId aSalesmanGroupDefinitionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets region ranking flat list
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @param aSalesmanGroupDefinitionId the identifier of the salesman group definition
	 * @param aDataFilter data filter.
	 * @return region ranking flat list
	 */
	List<BCiRegionRankingItemOTO> getRegionRankingItemList(
			BCcDataId aCompetitionId, BCcDataId aSalesmanGroupDefinitionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets region ranking flat count
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @param aSalesmanGroupDefinitionId the identifier of the salesman group definition
	 * @param aDataFilter the data filter
	 * @return region ranking count
	 */
	Long getRegionRankingCount(
			BCcDataId aCompetitionId,
			BCcDataId aSalesmanGroupDefinitionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets the salesman ranking report item list
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @return the salesman ranking report item list
	 */
	List<BCiSalesmanRankingReportItemOTO> getSalesmanRankingReportItemList(BCcDataId aCompetitionId);

}
