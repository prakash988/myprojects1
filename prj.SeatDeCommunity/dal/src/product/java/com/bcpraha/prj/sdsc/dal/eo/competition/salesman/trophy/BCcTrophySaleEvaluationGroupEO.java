package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesmanGroupDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotterySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcTrophySaleEvaluationGroupEO}</p>
 * <p>Description: Trophy sale evaluation group EO</p>
 * <p>Copyright: Copyright (c) 2010 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2526 $
 * @date 26.1.2011 22:11:58
 */

@Entity
@Table(name = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.SEQUENCE_NAME)
})
public class BCcTrophySaleEvaluationGroupEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.TROPHY_SE_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.TROPHY_SE_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.TROPHY_SE_GROUP_ID_NULLABLE, unique = true)
	private BCcDataId trophySaleEvaluationGroupId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.TROPHY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.TROPHY_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.TROPHY_ID_NULLABLE)
	private BCcTrophyEO trophy;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.SALE_EVALUATION_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.SALE_EVALUATION_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.SALE_EVALUATION_GROUP_ID_NULLABLE)
	private BCcSaleEvaluationGroupEO saleEvaluationGroup;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.SALESMAN_GROUP_DEF_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.SALESMAN_GROUP_DEF_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.SALESMAN_GROUP_DEF_ID_NULLABLE)
	private BCcSalesmanGroupDefinitionEO salesmanGroupDefinition;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.LOTTERY_SE_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.LOTTERY_SE_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.LOTTERY_SE_GROUP_ID_NULLABLE)
	private BCcLotterySaleEvaluationGroupEO lotterySaleEvaluationGroup;

	@Column(name = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.TROPHY_GROUP_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.TROPHY_GROUP_NUMBER_NULLABLE)
	private Integer trophyGroupNumber;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.TROPHY_EVALUATION_START_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.TROPHY_EVALUATION_START_DATE_NULLABLE)
	private Date trophyEvaluationStartDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.TROPHY_EVALUATION_END_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.TROPHY_EVALUATION_END_DATE_NULLABLE)
	private Date trophyEvaluationEndDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.SALE_REGISTRATION_START_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.SALE_REGISTRATION_START_DATE_NULLABLE)
	private Date saleRegistrationStartDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.SALE_REGISTRATION_END_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.SALE_REGISTRATION_END_DATE_NULLABLE)
	private Date saleRegistrationEndDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.FIRST_REGISTRATION_START_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.FIRST_REGISTRATION_START_DATE_NULLABLE)
	private Date firstRegistrationStartDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.FIRST_REGISTRATION_END_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.FIRST_REGISTRATION_END_DATE_NULLABLE)
	private Date firstRegistrationEndDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.TROPHY_ACTIVE_SINCE_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.TROPHY_ACTIVE_SINCE_NULLABLE)
	private Date trophyActiveSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.TROPHY_ACTIVE_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.TROPHY_ACTIVE_UNTIL_NULLABLE)
	private Date trophyActiveUntil;

	@Column(name = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.ONLY_WON_TROPHY_VISIBLE_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.ONLY_WON_TROPHY_VISIBLE_NULLABLE)
	private boolean onlyWonTrophyVisible;

	@Column(name = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@Column(name = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.IS_PRIZE_GENERATION_EXECUTED_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.IS_PRIZE_GENERATION_EXECUTED_NULLABLE)
	private boolean isPrizeGenerationExecuted;

	/**
	 * Constructs {@link BCcTrophySaleEvaluationGroupEO}
	 */
	public BCcTrophySaleEvaluationGroupEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getTrophySaleEvaluationGroupId();
	}

	/**
	 * @return the trophySaleEvaluationGroupId
	 */
	public BCcDataId getTrophySaleEvaluationGroupId() {
		return trophySaleEvaluationGroupId;
	}

	/**
	 * @return the trophy
	 */
	public BCcTrophyEO getTrophy() {
		return trophy;
	}

	/**
	 * @param aTrophy the trophy to set
	 */
	public void setTrophy(BCcTrophyEO aTrophy) {
		trophy = aTrophy;
	}

	/**
	 * @return the saleEvaluationGroup
	 */
	public BCcSaleEvaluationGroupEO getSaleEvaluationGroup() {
		return saleEvaluationGroup;
	}

	/**
	 * @param aSaleEvaluationGroup the saleEvaluationGroup to set
	 */
	public void setSaleEvaluationGroup(BCcSaleEvaluationGroupEO aSaleEvaluationGroup) {
		saleEvaluationGroup = aSaleEvaluationGroup;
	}

	/**
	 * @return the salesmanGroupDefinition
	 */
	public BCcSalesmanGroupDefinitionEO getSalesmanGroupDefinition() {
		return salesmanGroupDefinition;
	}

	/**
	 * @param aSalesmanGroupDefinition the salesmanGroupDefinition to set
	 */
	public void setSalesmanGroupDefinition(BCcSalesmanGroupDefinitionEO aSalesmanGroupDefinition) {
		salesmanGroupDefinition = aSalesmanGroupDefinition;
	}

	/**
	 * @return the lotterySaleEvaluationGroup
	 */
	public BCcLotterySaleEvaluationGroupEO getLotterySaleEvaluationGroup() {
		return lotterySaleEvaluationGroup;
	}

	/**
	 * @param aLotterySaleEvaluationGroup the lotterySaleEvaluationGroup to set
	 */
	public void setLotterySaleEvaluationGroup(BCcLotterySaleEvaluationGroupEO aLotterySaleEvaluationGroup) {
		lotterySaleEvaluationGroup = aLotterySaleEvaluationGroup;
	}

	/**
	 * @return the trophyGroupNumber
	 */
	public Integer getTrophyGroupNumber() {
		return trophyGroupNumber;
	}

	/**
	 * @param aTrophyGroupNumber the trophyGroupNumber to set
	 */
	public void setTrophyGroupNumber(Integer aTrophyGroupNumber) {
		trophyGroupNumber = aTrophyGroupNumber;
	}

	/**
	 * @return the trophyEvaluationStartDate
	 */
	public Date getTrophyEvaluationStartDate() {
		return trophyEvaluationStartDate;
	}

	/**
	 * @param aTrophyEvaluationStartDate the trophyEvaluationStartDate to set
	 */
	public void setTrophyEvaluationStartDate(Date aTrophyEvaluationStartDate) {
		trophyEvaluationStartDate = aTrophyEvaluationStartDate;
	}

	/**
	 * @return the trophyEvaluationEndDate
	 */
	public Date getTrophyEvaluationEndDate() {
		return trophyEvaluationEndDate;
	}

	/**
	 * @param aTrophyEvaluationEndDate the trophyEvaluationEndDate to set
	 */
	public void setTrophyEvaluationEndDate(Date aTrophyEvaluationEndDate) {
		trophyEvaluationEndDate = aTrophyEvaluationEndDate;
	}

	/**
	 * @return the saleRegistrationStartDate
	 */
	public Date getSaleRegistrationStartDate() {
		return saleRegistrationStartDate;
	}

	/**
	 * @param aSaleRegistrationStartDate the saleRegistrationStartDate to set
	 */
	public void setSaleRegistrationStartDate(Date aSaleRegistrationStartDate) {
		saleRegistrationStartDate = aSaleRegistrationStartDate;
	}

	/**
	 * @return the saleRegistrationEndDate
	 */
	public Date getSaleRegistrationEndDate() {
		return saleRegistrationEndDate;
	}

	/**
	 * @param aSaleRegistrationEndDate the saleRegistrationEndDate to set
	 */
	public void setSaleRegistrationEndDate(Date aSaleRegistrationEndDate) {
		saleRegistrationEndDate = aSaleRegistrationEndDate;
	}

	/**
	 * @return the firstRegistrationStartDate
	 */
	public Date getFirstRegistrationStartDate() {
		return firstRegistrationStartDate;
	}

	/**
	 * @param aFirstRegistrationStartDate the firstRegistrationStartDate
	 */
	public void setFirstRegistrationStartDate(Date aFirstRegistrationStartDate) {
		firstRegistrationStartDate = aFirstRegistrationStartDate;
	}

	/**
	 * @return the firstRegistrationEndDate
	 */
	public Date getFirstRegistrationEndDate() {
		return firstRegistrationEndDate;
	}

	/**
	 * @param aFirstRegistrationEndDate the firstRegistrationEndDate
	 */
	public void setFirstRegistrationEndDate(Date aFirstRegistrationEndDate) {
		firstRegistrationEndDate = aFirstRegistrationEndDate;
	}

	/**
	 * @return the trophyActiveSince
	 */
	public Date getTrophyActiveSince() {
		return trophyActiveSince;
	}

	/**
	 * @param aTrophyActiveSince the trophyActiveSince
	 */
	public void setTrophyActiveSince(Date aTrophyActiveSince) {
		trophyActiveSince = aTrophyActiveSince;
	}

	/**
	 * @return the trophyActiveUntil
	 */
	public Date getTrophyActiveUntil() {
		return trophyActiveUntil;
	}

	/**
	 * @param aTrophyActiveUntil the trophyActiveUntil
	 */
	public void setTrophyActiveUntil(Date aTrophyActiveUntil) {
		trophyActiveUntil = aTrophyActiveUntil;
	}

	/**
	 * @return the onlyWonTrophyVisible
	 */
	public boolean isOnlyWonTrophyVisible() {
		return onlyWonTrophyVisible;
	}

	/**
	 * @param aOnlyWonTrophyVisible the onlyWonTrophyVisible to set
	 */
	public void setOnlyWonTrophyVisible(boolean aOnlyWonTrophyVisible) {
		onlyWonTrophyVisible = aOnlyWonTrophyVisible;
	}

	/**
	 * @return the sortOrder
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * @param aSortOrder the sortOrder to set
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

	/**
	 * @return the prizesGenerated
	 */
	public boolean isPrizeGenerationExecuted() {
		return isPrizeGenerationExecuted;
	}

	/**
	 * @param aPrizeGenerationExecuted the prizesGenerated
	 */
	public void setPrizeGenerationExecuted(boolean aPrizeGenerationExecuted) {
		isPrizeGenerationExecuted = aPrizeGenerationExecuted;
	}

}
