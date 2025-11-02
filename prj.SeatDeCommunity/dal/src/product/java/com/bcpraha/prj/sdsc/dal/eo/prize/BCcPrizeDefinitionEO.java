package com.bcpraha.prj.sdsc.dal.eo.prize;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeRefusalDeadlineType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.competition.BCcPrizeRefusalDeadlineTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.common.competition.BCcPrizeTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDepartmentEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCiDepartmentDependentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPrizeDefinitionEO}
 * </p>
 * <p>
 * Description: The prize EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1346 $
 * @date 13.5.2019 9:37:58
 */

@Entity
@Table(name = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.SEQUENCE_NAME)
})
public class BCcPrizeDefinitionEO extends BCcCommonPersistentEO implements BCiDepartmentDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_DEFINITION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_DEFINITION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_DEFINITION_ID_NULLABLE, unique = true)
	private BCcDataId prizeDefinitionId;

	@Nullable(BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.DEPARTMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.DEPARTMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.DEPARTMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.DEPARTMENT_ID_NULLABLE)
	private BCcDepartmentEO department;
	
	@Nullable(BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.YEAR_NULLABLE)
	@Column(name = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.YEAR_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.YEAR_NULLABLE)
	private Integer year;

	@Nullable(BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_CODE_LENGTH)
	@Column(name = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_CODE_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_CODE_NULLABLE, length = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_CODE_LENGTH)
	private String prizeCode;

	@Nullable(BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_NAME_LENGTH)
	@Column(name = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_NAME_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_NAME_NULLABLE, length = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_NAME_LENGTH)
	private String prizeName;

	@Nullable(BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_COUNT_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_COUNT_NULLABLE)
	private Integer prizeCount;

	@Nullable(BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRICE_NULLABLE)
	@Column(name = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRICE_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRICE_NULLABLE)
	private BigDecimal price;

	@Nullable(BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.IS_PRIZE_SPLIT_POSSIBLE_NULLABLE)
	@Column(name = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.IS_PRIZE_SPLIT_POSSIBLE_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.IS_PRIZE_SPLIT_POSSIBLE_NULLABLE)
	private boolean isPrizeSplitPossible;

	@Nullable(BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_TYPE_NULLABLE)
	@Type(type = BCcPrizeTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_TYPE_NULLABLE)
	private BCnPrizeType prizeType;

	@Nullable(BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.LOTTERY_PRIZE_ID_NULLABLE)
	@OneToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.LOTTERY_PRIZE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.LOTTERY_PRIZE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.LOTTERY_PRIZE_ID_NULLABLE)
	private BCcLotteryPrizeEO lotteryPrize;

	@Nullable(BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.TROPHY_SE_GROUP_ID_NULLABLE)
	@OneToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.TROPHY_SE_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.TROPHY_SE_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.TROPHY_SE_GROUP_ID_NULLABLE)
	private BCcTrophySaleEvaluationGroupEO trophySaleEvaluationGroup;

	@Nullable(BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_AVAILABLE_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_AVAILABLE_AT_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_AVAILABLE_AT_NULLABLE)
	private Date prizeAvailableAt;

	@Nullable(BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_REFUSAL_DEADLINE_TYPE_NULLABLE)
	@Type(type = BCcPrizeRefusalDeadlineTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_REFUSAL_DEADLINE_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_REFUSAL_DEADLINE_TYPE_NULLABLE)
	private BCnPrizeRefusalDeadlineType prizeRefusalDeadlineType;

	@Nullable(BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.REFUSAL_DEADLINE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.REFUSAL_DEADLINE_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.REFUSAL_DEADLINE_NULLABLE)
	private Date refusalDeadline;

	@Nullable(BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.REFUSAL_DECISION_PERIOD_NULLABLE)
	@Column(name = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.REFUSAL_DECISION_PERIOD_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_DEFINITION_ENTITY.REFUSAL_DECISION_PERIOD_NULLABLE)
	private Integer refusalDecisionPeriod;

	/**
	 * Constructs {@link BCcPrizeDefinitionEO}
	 */
	public BCcPrizeDefinitionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getPrizeDefinitionId();
	}

	/**
	 * @return the prizeDefinitionId
	 */
	public BCcDataId getPrizeDefinitionId() {
		return prizeDefinitionId;
	}

	/**
	 * @return the department
	 */
	@Override
	public BCcDepartmentEO getDepartment() {
		return department;
	}

	/**
	 * @param aDepartment the department
	 */
	public void setDepartment(BCcDepartmentEO aDepartment) {
		department = aDepartment;
	}

	/**
	 * @return the year
	 */
	public Integer getYear() {
		return year;
	}

	/**
	 * @param aYear the year
	 */
	public void setYear(Integer aYear) {
		year = aYear;
	}

	/**
	 * @return the prize code
	 */
	public String getPrizeCode() {
		return prizeCode;
	}

	/**
	 * @param aPrizeCode the prize code
	 */
	public void setPrizeCode(String aPrizeCode) {
		prizeCode = aPrizeCode;
	}

	/**
	 * @return the prize name
	 */
	public String getPrizeName() {
		return prizeName;
	}

	/**
	 * @param aPrizeName the prize name
	 */
	public void setPrizeName(String aPrizeName) {
		prizeName = aPrizeName;
	}

	/**
	 * @return the prizeCount
	 */
	public Integer getPrizeCount() {
		return prizeCount;
	}

	/**
	 * @param aPrizeCount the prizeCount
	 */
	public void setPrizeCount(Integer aPrizeCount) {
		prizeCount = aPrizeCount;
	}

	/**
	 * @return the price
	 */
	public BigDecimal getPrice() {
		return price;
	}

	/**
	 * @param aPrice the price
	 */
	public void setPrice(BigDecimal aPrice) {
		price = aPrice;
	}

	/**
	 * @return the prizeSplitPossible
	 */
	public boolean isPrizeSplitPossible() {
		return isPrizeSplitPossible;
	}

	/**
	 * @param aPrizeSplitPossible the prizeSplitPossible
	 */
	public void setPrizeSplitPossible(boolean aPrizeSplitPossible) {
		isPrizeSplitPossible = aPrizeSplitPossible;
	}

	/**
	 * @return the prizeType
	 */
	public BCnPrizeType getPrizeType() {
		return prizeType;
	}

	/**
	 * @param aPrizeType the prizeType
	 */
	public void setPrizeType(BCnPrizeType aPrizeType) {
		prizeType = aPrizeType;
	}

	/**
	 * @return the lotteryPrize
	 */
	public BCcLotteryPrizeEO getLotteryPrize() {
		return lotteryPrize;
	}

	/**
	 * @param aLotteryPrize the lotteryPrize
	 */
	public void setLotteryPrize(BCcLotteryPrizeEO aLotteryPrize) {
		lotteryPrize = aLotteryPrize;
	}

	/**
	 * @return the trophySaleEvaluationGroup
	 */
	public BCcTrophySaleEvaluationGroupEO getTrophySaleEvaluationGroup() {
		return trophySaleEvaluationGroup;
	}

	/**
	 * @param aTrophySaleEvaluationGroup the trophySaleEvaluationGroup
	 */
	public void setTrophySaleEvaluationGroup(BCcTrophySaleEvaluationGroupEO aTrophySaleEvaluationGroup) {
		trophySaleEvaluationGroup = aTrophySaleEvaluationGroup;
	}

	/**
	 * @return the prizeAvailableAt
	 */
	public Date getPrizeAvailableAt() {
		return prizeAvailableAt;
	}

	/**
	 * @param aPrizeAvailableAt the prizeAvailableAt
	 */
	public void setPrizeAvailableAt(Date aPrizeAvailableAt) {
		prizeAvailableAt = aPrizeAvailableAt;
	}

	/**
	 * @return the prizeRefusalDeadlineType
	 */
	public BCnPrizeRefusalDeadlineType getPrizeRefusalDeadlineType() {
		return prizeRefusalDeadlineType;
	}

	/**
	 * @param aPrizeRefusalDeadlineType the prizeRefusalDeadlineType
	 */
	public void setPrizeRefusalDeadlineType(BCnPrizeRefusalDeadlineType aPrizeRefusalDeadlineType) {
		prizeRefusalDeadlineType = aPrizeRefusalDeadlineType;
	}

	/**
	 * @return the refusalDeadline
	 */
	public Date getRefusalDeadline() {
		return refusalDeadline;
	}

	/**
	 * @param aRefusalDeadline the refusalDeadline
	 */
	public void setRefusalDeadline(Date aRefusalDeadline) {
		refusalDeadline = aRefusalDeadline;
	}

	/**
	 * @return the refusalDecisionPeriod
	 */
	public Integer getRefusalDecisionPeriod() {
		return refusalDecisionPeriod;
	}

	/**
	 * @param aRefusalDecisionPeriod the refusalDecisionPeriod
	 */
	public void setRefusalDecisionPeriod(Integer aRefusalDecisionPeriod) {
		refusalDecisionPeriod = aRefusalDecisionPeriod;
	}
}
