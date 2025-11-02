package com.bcpraha.prj.psafs.bl.core.protocol.solicitation.analaysis;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisSourceDataItemOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationAnalysisCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationAnalysisKpiEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupProtocolBaseConditionEO;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationAnalyser}
 * </p>
 * <p>
 * Description: Protocol solicitation analyzer
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.11.2023 12:12
 */
@Component
public class BCcProtocolSolicitationAnalyser {

	@Autowired
	private BCiDaoManager daoManager;

	/**
	 * @param aProtocolSolicitationAnalysisCarModelEO protocol solicitation analysis car model EO
	 * @return key
	 */
	public BCiProtocolSolicitationAnalysisKey createProtocolSolicitationAnalysisKey(BCcProtocolSolicitationAnalysisCarModelEO aProtocolSolicitationAnalysisCarModelEO) {
		return new BCcProtocolSolicitationAnalysisKey(
				aProtocolSolicitationAnalysisCarModelEO.getProtocolBaseConditionCarModel().getProtocolBaseConditionCarModelId(),
				aProtocolSolicitationAnalysisCarModelEO.getDealerSalesArea() != null
						? aProtocolSolicitationAnalysisCarModelEO.getDealerSalesArea().getSalesAreaId()
						: null,
				aProtocolSolicitationAnalysisCarModelEO.getZoneManagerSalesArea() != null
						? aProtocolSolicitationAnalysisCarModelEO.getZoneManagerSalesArea().getSalesAreaId()
						: null,
				aProtocolSolicitationAnalysisCarModelEO.getDealer() != null
						? aProtocolSolicitationAnalysisCarModelEO.getDealer().getDealerId()
						: null,
				aProtocolSolicitationAnalysisCarModelEO.getDealerPerson() != null
						? aProtocolSolicitationAnalysisCarModelEO.getDealerPerson().getDealerPersonId()
						: null
		);
	}

	/**
	 * Analyse protocol solicitation data
	 *
	 * @param aProtocolSolicitationAnalysisKpiEO protocol solicitation analysis kpi EO
	 * @param aScoringGroupProtocolBaseConditionEO scoring group protocol base condition EO
	 * @return analysis data
	 */
	public Map<BCiProtocolSolicitationAnalysisKey, ? extends BCiProtocolSolicitationAnalysisValue> analyseProtocolSolicitations(
			BCcProtocolSolicitationAnalysisKpiEO aProtocolSolicitationAnalysisKpiEO,
			BCcScoringGroupProtocolBaseConditionEO aScoringGroupProtocolBaseConditionEO) {

		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcScoringGroupEO scoringGroupEO = aScoringGroupProtocolBaseConditionEO.getScoringGroupProtocolType().getScoringGroup();
		BCcProtocolBaseConditionEO protocolBaseConditionEO = aScoringGroupProtocolBaseConditionEO.getProtocolBaseCondition();

		LocalDate currentDate = BCsCommonUtils.resolveLocalDate(BCsDateTimeUtils.createCurrentDate());
		LocalDate startDate = currentDate.minusDays(aProtocolSolicitationAnalysisKpiEO.getAnalysisPeriodInDays());
		BCcDateRange dateRange = BCcDateRange.of(
				BCsCommonUtils.normalizeValidSince(startDate),
				BCsCommonUtils.normalizeValidUntil(currentDate));

		List<BCiProtocolSolicitationAnalysisSourceDataItemOTO> protocolSolicitationAnalysisSourceDataList = protocolDAO.getProtocolSolicitationAnalysisSourceDataItem(
				scoringGroupEO.getScoringGroupId(),
				protocolBaseConditionEO.getProtocolBaseConditionId(),
				dateRange,
				Set.of(BCnProtocolRequestState.APPROVED, BCnProtocolRequestState.REJECTED));

		Map<BCiProtocolSolicitationAnalysisKey, BCcProtocolSolicitationAnalysisValue> map = new HashMap<>();
		List<BCcProtocolSolicitationAnalysisKeyCreator> solicitationAnalysisKeyCreatorList = resolveKeyCreatorList();
		for (BCiProtocolSolicitationAnalysisSourceDataItemOTO protocolSolicitationAnalysisSourceDataItemOTO : protocolSolicitationAnalysisSourceDataList) {

			solicitationAnalysisKeyCreatorList.stream()
					.map(e -> e.createKey(
							protocolSolicitationAnalysisSourceDataItemOTO.getProtocolBaseConditionCarModelId(),
							protocolSolicitationAnalysisSourceDataItemOTO.getDealerSalesAreaId(),
							protocolSolicitationAnalysisSourceDataItemOTO.getZoneManagerSalesAreaId(),
							protocolSolicitationAnalysisSourceDataItemOTO.getDealerId(),
							protocolSolicitationAnalysisSourceDataItemOTO.getDealerPersonId()))
					.distinct()
					.forEach(e -> map.merge(
							e,
							new BCcProtocolSolicitationAnalysisValue(
									protocolSolicitationAnalysisSourceDataItemOTO.getProtocolSolicitationCount(),
									protocolSolicitationAnalysisSourceDataItemOTO.getManualProtocolSolicitationCount(),
									protocolSolicitationAnalysisSourceDataItemOTO.getTotalRequestedDiscount(),
									protocolSolicitationAnalysisSourceDataItemOTO.getTotalApprovedDiscount()),
							(aProtocolSolicitationAnalysisValue, aProtocolSolicitationAnalysisValue2) -> {
								aProtocolSolicitationAnalysisValue.merge(aProtocolSolicitationAnalysisValue2);
								return aProtocolSolicitationAnalysisValue;
							}));
		}

		return map;
	}

	private List<BCcProtocolSolicitationAnalysisKeyCreator> resolveKeyCreatorList() {
		return List.of(
				new BCcProtocolSolicitationAnalysisKeyCreator(false, false, false, false),
				new BCcProtocolSolicitationAnalysisKeyCreator(true, false, false, false),
				new BCcProtocolSolicitationAnalysisKeyCreator(true, true, false, false),
				new BCcProtocolSolicitationAnalysisKeyCreator(true, true, true, false),
				new BCcProtocolSolicitationAnalysisKeyCreator(true, true, true, true));
	}

	private static class BCcProtocolSolicitationAnalysisKeyCreator {

		private final boolean isZoneManagerSalesAreaIdRelevant;
		private final boolean isDealerSalesAreaIdRelevant;
		private final boolean isDealerIdRelevant;
		private final boolean isDealerPersonIdRelevant;

		public BCcProtocolSolicitationAnalysisKeyCreator(
				boolean aIsZoneManagerSalesAreaIdRelevant, boolean aIsDealerSalesAreaIdRelevant,
				boolean aIsDealerIdRelevant,
				boolean aIsDealerPersonIdRelevant) {
			isDealerSalesAreaIdRelevant = aIsDealerSalesAreaIdRelevant;
			isZoneManagerSalesAreaIdRelevant = aIsZoneManagerSalesAreaIdRelevant;
			isDealerIdRelevant = aIsDealerIdRelevant;
			isDealerPersonIdRelevant = aIsDealerPersonIdRelevant;
		}

		public BCiProtocolSolicitationAnalysisKey createKey(
				BCcDataId aProtocolBaseConditionCarModelId,
				BCcDataId aDealerSalesAreaId,
				BCcDataId aZoneManagerSalesAreaId,
				BCcDataId aDealerId,
				BCcDataId aDealerPersonId) {

			return new BCcProtocolSolicitationAnalysisKey(
					aProtocolBaseConditionCarModelId,
					isDealerSalesAreaIdRelevant ? aDealerSalesAreaId : null,
					isZoneManagerSalesAreaIdRelevant ? aZoneManagerSalesAreaId : null,
					isDealerIdRelevant ? aDealerId : null,
					isDealerPersonIdRelevant ? aDealerPersonId : null);
		}

	}

	private static class BCcProtocolSolicitationAnalysisKey implements BCiProtocolSolicitationAnalysisKey {

		private final BCcDataId protocolBaseConditionCarModelId;
		private final BCcDataId dealerSalesAreaId;
		private final BCcDataId zoneManagerSalesAreaId;
		private final BCcDataId dealerId;
		private final BCcDataId dealerPersonId;

		public BCcProtocolSolicitationAnalysisKey(
				BCcDataId aProtocolBaseConditionCarModelId,
				BCcDataId aDealerSalesAreaId,
				BCcDataId aZoneManagerSalesAreaId,
				BCcDataId aDealerId,
				BCcDataId aDealerPersonId) {
			protocolBaseConditionCarModelId = aProtocolBaseConditionCarModelId;
			dealerSalesAreaId = aDealerSalesAreaId;
			zoneManagerSalesAreaId = aZoneManagerSalesAreaId;
			dealerId = aDealerId;
			dealerPersonId = aDealerPersonId;
		}

		public BCcDataId getProtocolBaseConditionCarModelId() {
			return protocolBaseConditionCarModelId;
		}

		public BCcDataId getDealerSalesAreaId() {
			return dealerSalesAreaId;
		}

		public BCcDataId getZoneManagerSalesAreaId() {
			return zoneManagerSalesAreaId;
		}

		public BCcDataId getDealerId() {
			return dealerId;
		}

		public BCcDataId getDealerPersonId() {
			return dealerPersonId;
		}

		@Override
		public boolean equals(Object aO) {
			if (this == aO) {
				return true;
			}
			if (aO == null || getClass() != aO.getClass()) {
				return false;
			}
			BCcProtocolSolicitationAnalysisKey that = (BCcProtocolSolicitationAnalysisKey) aO;
			return Objects.equals(protocolBaseConditionCarModelId, that.protocolBaseConditionCarModelId)
					&& Objects.equals(dealerSalesAreaId, that.dealerSalesAreaId)
					&& Objects.equals(zoneManagerSalesAreaId, that.zoneManagerSalesAreaId)
					&& Objects.equals(dealerId, that.dealerId)
					&& Objects.equals(dealerPersonId, that.dealerPersonId);
		}

		@Override
		public int hashCode() {
			return Objects.hash(protocolBaseConditionCarModelId, dealerSalesAreaId, zoneManagerSalesAreaId, dealerId, dealerPersonId);
		}
	}

	private static class BCcProtocolSolicitationAnalysisValue implements BCiProtocolSolicitationAnalysisValue {

		private Integer protocolSolicitationCount;
		private Integer manualProtocolSolicitationCount;
		private BigDecimal totalRequestedDiscount;
		private BigDecimal totalApprovedDiscount;

		public BCcProtocolSolicitationAnalysisValue(
				Integer aProtocolSolicitationCount,
				Integer aManualProtocolSolicitationCount,
				BigDecimal aTotalRequestedDiscount,
				BigDecimal aTotalApprovedDiscount) {

			protocolSolicitationCount = aProtocolSolicitationCount;
			manualProtocolSolicitationCount = aManualProtocolSolicitationCount;
			totalRequestedDiscount = aTotalRequestedDiscount;
			totalApprovedDiscount = aTotalApprovedDiscount;
		}

		public BigDecimal getAverageRequestedDiscount() {
			return resolveAverageDiscount(manualProtocolSolicitationCount, totalRequestedDiscount);
		}

		public BigDecimal getAverageApprovedDiscount() {
			return resolveAverageDiscount(manualProtocolSolicitationCount, totalApprovedDiscount);
		}

		private BigDecimal resolveAverageDiscount(Integer aTotalCount, BigDecimal aTotalDiscount) {
			if (aTotalCount == null || aTotalCount < 1) {
				return null;
			}

			return aTotalDiscount.divide(new BigDecimal(aTotalCount), 2, RoundingMode.HALF_UP);
		}

		public Integer getProtocolSolicitationCount() {
			return protocolSolicitationCount;
		}

		public Integer getManualProtocolSolicitationCount() {
			return manualProtocolSolicitationCount;
		}

		public BigDecimal getTotalRequestedDiscount() {
			return totalRequestedDiscount;
		}

		public BigDecimal getTotalApprovedDiscount() {
			return totalApprovedDiscount;
		}

		public void merge(BCcProtocolSolicitationAnalysisValue aOtherValue) {
			this.protocolSolicitationCount = BCsCommonUtils.sumIntegers(
					this.protocolSolicitationCount,
					aOtherValue.getProtocolSolicitationCount());
			this.manualProtocolSolicitationCount = BCsCommonUtils.sumIntegers(
					this.manualProtocolSolicitationCount,
					aOtherValue.getManualProtocolSolicitationCount());
			this.totalApprovedDiscount = BCsCommonUtils.sumBigDecimals(this.totalApprovedDiscount, aOtherValue.getTotalApprovedDiscount());
			this.totalRequestedDiscount = BCsCommonUtils.sumBigDecimals(this.totalRequestedDiscount, aOtherValue.getTotalRequestedDiscount());
		}

	}

}
