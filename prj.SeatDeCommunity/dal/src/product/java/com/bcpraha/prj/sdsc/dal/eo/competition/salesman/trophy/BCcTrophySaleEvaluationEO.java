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
import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophySaleEvaluationState;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.competition.BCcTrophySaleEvaluationStateEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSaleEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcTrophySaleEvaluationEO}
 * </p>
 * <p>
 * Description: Trophy sale evaluation EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2526 $
 * @date 15.12.2010 14:14:58
 */

@Entity
@Table(name = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.SEQUENCE_NAME)
})
public class BCcTrophySaleEvaluationEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.TROPHY_SALE_EVALUATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.TROPHY_SALE_EVALUATION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.TROPHY_SALE_EVALUATION_ID_NULLABLE, unique = true)
	private BCcDataId trophySaleEvaluationId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.TROPHY_SE_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.TROPHY_SE_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.TROPHY_SE_GROUP_ID_NULLABLE)
	private BCcTrophySaleEvaluationGroupEO trophySaleEvaluationGroup;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.SALE_EVALUATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.SALE_EVALUATION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.SALE_EVALUATION_ID_NULLABLE)
	private BCcSaleEvaluationEO saleEvaluation;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.SALESMAN_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.SALESMAN_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.SALESMAN_ID_NULLABLE)
	private BCcSalesmanEO salesman;

	@Column(name = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.ORIGINAL_COMMISSION_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.ORIGINAL_COMMISSION_NUMBER_NULLABLE, length = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.ORIGINAL_COMMISSION_NUMBER_LENGTH)
	private String originalCommissionNumber;

	@Column(name = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.ORIGINAL_COMMISSION_YEAR_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.ORIGINAL_COMMISSION_YEAR_NULLABLE)
	private Integer originalCommissionYear;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.ORIGINAL_REGISTRATION_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.ORIGINAL_REGISTRATION_DATE_NULLABLE)
	private Date originalRegistrationDate;

	@Type(type = BCcTrophySaleEvaluationStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.TROPHY_SALE_EVALUATION_STATE_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.TROPHY_SALE_EVALUATION_STATE_NULLABLE)
	private BCnTrophySaleEvaluationState trophySaleEvaluationState;

	@Column(name = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.POINTS_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.POINTS_NULLABLE)
	private Integer points;

	@Column(name = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.COINS_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.COINS_NULLABLE)
	private Integer coins;

	@Column(name = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.LOTTERY_TICKETS_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.LOTTERY_TICKETS_NULLABLE)
	private Integer lotteryTickets;

	/**
	 * Constructs {@link BCcTrophySaleEvaluationEO}
	 */
	public BCcTrophySaleEvaluationEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getTrophySaleEvaluationId();
	}

	/**
	 * @return the trophySaleEvaluationId
	 */
	public BCcDataId getTrophySaleEvaluationId() {
		return trophySaleEvaluationId;
	}

	/**
	 * @return the trophySaleEvaluationGroup
	 */
	public BCcTrophySaleEvaluationGroupEO getTrophySaleEvaluationGroup() {
		return trophySaleEvaluationGroup;
	}

	/**
	 * @param aTrophySaleEvaluationGroup the trophySaleEvaluationGroup to set
	 */
	public void setTrophySaleEvaluationGroup(BCcTrophySaleEvaluationGroupEO aTrophySaleEvaluationGroup) {
		trophySaleEvaluationGroup = aTrophySaleEvaluationGroup;
	}

	/**
	 * @return the trophySaleEvaluationGroupId
	 */
	public BCcDataId getTrophySaleEvaluationGroupId() {
		if (trophySaleEvaluationGroup == null) {
			return null;
		}
		else {
			return trophySaleEvaluationGroup.getTrophySaleEvaluationGroupId();
		}
	}

	/**
	 * @return the saleEvaluation
	 */
	public BCcSaleEvaluationEO getSaleEvaluation() {
		return saleEvaluation;
	}

	/**
	 * @param aSaleEvaluation the saleEvaluation to set
	 */
	public void setSaleEvaluation(BCcSaleEvaluationEO aSaleEvaluation) {
		saleEvaluation = aSaleEvaluation;
	}

	/**
	 * @return the saleEvaluationId
	 */
	public BCcDataId getSaleEvaluationId() {
		if (saleEvaluation == null) {
			return null;
		}
		else {
			return saleEvaluation.getSaleEvaluationId();
		}
	}

	/**
	 * @return the salesman
	 */
	public BCcSalesmanEO getSalesman() {
		return salesman;
	}

	/**
	 * @param aSalesman the salesman
	 */
	public void setSalesman(BCcSalesmanEO aSalesman) {
		salesman = aSalesman;
	}

	/**
	 * @return the originalCommissionNumber
	 */
	public String getOriginalCommissionNumber() {
		return originalCommissionNumber;
	}

	/**
	 * @param aOriginalCommissionNumber the originalCommissionNumber
	 */
	public void setOriginalCommissionNumber(String aOriginalCommissionNumber) {
		originalCommissionNumber = aOriginalCommissionNumber;
	}

	/**
	 * @return the originalCommissionYear
	 */
	public Integer getOriginalCommissionYear() {
		return originalCommissionYear;
	}

	/**
	 * @param aOriginalCommissionYear the originalCommissionYear
	 */
	public void setOriginalCommissionYear(Integer aOriginalCommissionYear) {
		originalCommissionYear = aOriginalCommissionYear;
	}

	/**
	 * @return the originalRegistrationDate
	 */
	public Date getOriginalRegistrationDate() {
		return originalRegistrationDate;
	}

	/**
	 * @param aOriginalRegistrationDate the originalRegistrationDate
	 */
	public void setOriginalRegistrationDate(Date aOriginalRegistrationDate) {
		originalRegistrationDate = aOriginalRegistrationDate;
	}

	/**
	 * @return the trophySaleEvaluationState
	 */
	public BCnTrophySaleEvaluationState getTrophySaleEvaluationState() {
		return trophySaleEvaluationState;
	}

	/**
	 * @param aTrophySaleEvaluationState the trophySaleEvaluationState
	 */
	public void setTrophySaleEvaluationState(BCnTrophySaleEvaluationState aTrophySaleEvaluationState) {
		trophySaleEvaluationState = aTrophySaleEvaluationState;
	}

	/**
	 * @return the points
	 */
	public Integer getPoints() {
		return points;
	}

	/**
	 * @param aPoints the points to set
	 */
	public void setPoints(Integer aPoints) {
		points = aPoints;
	}

	/**
	 * @return the coins
	 */
	public Integer getCoins() {
		return coins;
	}

	/**
	 * @param aCoins the coins to set
	 */
	public void setCoins(Integer aCoins) {
		coins = aCoins;
	}

	/**
	 * @return the lotteryTickets
	 */
	public Integer getLotteryTickets() {
		return lotteryTickets;
	}

	/**
	 * @param aLotteryTickets the lotteryTickets to set
	 */
	public void setLotteryTickets(Integer aLotteryTickets) {
		lotteryTickets = aLotteryTickets;
	}

}
